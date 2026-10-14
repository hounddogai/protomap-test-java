package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a strict withholding adjustment and its current status. */
public final class StrictWithholdingAdjustment {
    private final String code;
    private final String label;
    private final String contactEmail;
    private final double amount;
    private final double score;
    private final String ledgerCode;
    private final String description;
    private final String name;
    private StrictWithholdingAdjustmentStatus status;

    public StrictWithholdingAdjustment(
            String code,
            String label,
            String contactEmail,
            double amount,
            double score,
            String ledgerCode,
            String description,
            String name,
            StrictWithholdingAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.amount = amount;
        this.score = score;
        this.ledgerCode = ledgerCode;
        this.description = description;
        this.name = name;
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

    public double getAmount() {
        return amount;
    }

    public double getScore() {
        return score;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public StrictWithholdingAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(StrictWithholdingAdjustmentStatus status) {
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

    public boolean canMoveTo(StrictWithholdingAdjustmentStatus next) {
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
                return next == StrictWithholdingAdjustmentStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictWithholdingAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict withholding adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedValue() {
        return Math.round((amount - score) * 100.0) / 100.0;
    }

    public StrictWithholdingAdjustment copy() {
        return new StrictWithholdingAdjustment(
                code,
                label,
                contactEmail,
                amount,
                score,
                ledgerCode,
                description,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
