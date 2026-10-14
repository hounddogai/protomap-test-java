package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;

/** A receipt tier as the receipt team keeps it. */
public final class ReceiptTier {
    private final String code;
    private String label;
    private final int tenorDays;
    private int attempts;
    private final double amount;
    private String notes;
    private final boolean pinned;
    private final double budget;
    private int version;
    private final double approvalLimit;
    private ReceiptTierStatus status;

    public ReceiptTier(
            String code,
            String label,
            int tenorDays,
            int attempts,
            double amount,
            String notes,
            boolean pinned,
            double budget,
            int version,
            double approvalLimit,
            ReceiptTierStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.attempts = attempts;
        this.amount = amount;
        this.notes = notes;
        this.pinned = pinned;
        this.budget = budget;
        this.version = version;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getAmount() {
        return amount;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getBudget() {
        return budget;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ReceiptTierStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptTierStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ReceiptTierStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedVolume() {
        return Math.round((budget - amount) * 100.0) / 100.0;
    }

    public ReceiptTier copy() {
        return new ReceiptTier(
                code,
                label,
                tenorDays,
                attempts,
                amount,
                notes,
                pinned,
                budget,
                version,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
