package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.text.Text;

/** A fallback bank statement record. Its code is unique within a tenant. */
public final class FallbackBankStatementRecord {
    private final String code;
    private final String label;
    private final String contactEmail;
    private final String ownerId;
    private final String phone;
    private final int priority;
    private FallbackBankStatementRecordStatus status;

    public FallbackBankStatementRecord(
            String code,
            String label,
            String contactEmail,
            String ownerId,
            String phone,
            int priority,
            FallbackBankStatementRecordStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.ownerId = ownerId;
        this.phone = phone;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getPhone() {
        return phone;
    }

    public int getPriority() {
        return priority;
    }

    public FallbackBankStatementRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackBankStatementRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackBankStatementRecordStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackBankStatementRecordStatus.COMPLETED || next == FallbackBankStatementRecordStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FallbackBankStatementRecordStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackBankStatementRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback bank statement record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public FallbackBankStatementRecord copy() {
        return new FallbackBankStatementRecord(code, label, contactEmail, ownerId, phone, priority, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
