package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.text.Text;

/** A fallback policy breach record. Its code is unique within a tenant. */
public final class FallbackPolicyBreachRecord {
    private String code;
    private final String title;
    private int version;
    private int sequence;
    private final String ledgerCode;
    private final int quantity;
    private final int durationMinutes;
    private String unit;
    private FallbackPolicyBreachRecordStatus status;

    public FallbackPolicyBreachRecord(
            String code,
            String title,
            int version,
            int sequence,
            String ledgerCode,
            int quantity,
            int durationMinutes,
            String unit,
            FallbackPolicyBreachRecordStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.sequence = sequence;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public FallbackPolicyBreachRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPolicyBreachRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackPolicyBreachRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FallbackPolicyBreachRecordStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == FallbackPolicyBreachRecordStatus.REOPENED || next == FallbackPolicyBreachRecordStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == FallbackPolicyBreachRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackPolicyBreachRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback policy breach record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "fallback policy breach record", code);
    }

    public double adjustedValue() {
        return Math.round((double) sequence * (double) version * 100.0) / 100.0;
    }

    public FallbackPolicyBreachRecord copy() {
        return new FallbackPolicyBreachRecord(
                code,
                title,
                version,
                sequence,
                ledgerCode,
                quantity,
                durationMinutes,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
