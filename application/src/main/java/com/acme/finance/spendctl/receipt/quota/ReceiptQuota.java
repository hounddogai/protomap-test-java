package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;

/** A receipt quota as the receipt team keeps it. */
public final class ReceiptQuota {
    private final String code;
    private final String label;
    private final double floorValue;
    private final int attempts;
    private final int sequence;
    private final int valueDate;
    private final String checksum;
    private final String phone;
    private ReceiptQuotaStatus status;

    public ReceiptQuota(
            String code,
            String label,
            double floorValue,
            int attempts,
            int sequence,
            int valueDate,
            String checksum,
            String phone,
            ReceiptQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.attempts = attempts;
        this.sequence = sequence;
        this.valueDate = valueDate;
        this.checksum = checksum;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getSequence() {
        return sequence;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getPhone() {
        return phone;
    }

    public ReceiptQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptQuotaStatus status) {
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

    public boolean canMoveTo(ReceiptQuotaStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ReceiptQuotaStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round((floorValue + (double) attempts) * 100.0) / 100.0;
    }

    public ReceiptQuota copy() {
        return new ReceiptQuota(code, label, floorValue, attempts, sequence, valueDate, checksum, phone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
