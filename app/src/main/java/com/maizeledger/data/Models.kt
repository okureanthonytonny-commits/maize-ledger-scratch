package com.maizeledger.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Role { SUPPLIER, CONTRACTOR }
enum class AgreementStatus { OPEN, CLOSED }
enum class EntryType { MAIZE_PURCHASE, DELIVERY, PAYMENT_RECEIVED }

@Entity(tableName = "profiles")
data class ProfileEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val name: String,
  val phone: String = "",
  val role: Role,
  val createdAtEpochMs: Long
)

@Entity(tableName = "agreements")
data class AgreementEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val contractorId: Long,
  val title: String,
  val startDateIso: String,
  val endDateIso: String? = null,
  val status: AgreementStatus = AgreementStatus.OPEN,
  val statusChangedAtEpochMs: Long
)

@Entity(tableName = "entries")
data class EntryEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val dateIso: String,
  val type: EntryType,
  val profileId: Long,
  val agreementId: Long? = null,
  val item: String,
  val kg: Double? = null,
  val unitPriceUgx: Long,
  val calculatedAmountUgx: Long,
  val writtenAmountUgx: Long? = null,
  val hasMismatch: Boolean = false,
  val isCurrent: Boolean = true,
  val replacesEntryId: Long? = null,
  val createdAtEpochMs: Long
)
