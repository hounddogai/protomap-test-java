package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;

/** A capped spend limit review as the spend limit team keeps it. */
public final class CappedSpendLimitReview {
    private final String code;
    private final String label;
    private final double taxRate;
    private final String source;
    private final int quantity;
    private final double ceiling;
    private final String entityCode;
    private final double score;
    private final int durationMinutes;
    private final String notes;
    private CappedSpendLimitReviewStatus status;

    public CappedSpendLimitReview(
            String code,
            String label,
            double taxRate,
            String source,
            int quantity,
            double ceiling,
            String entityCode,
            double score,
            int durationMinutes,
            String notes,
            CappedSpendLimitReviewStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.source = source;
        this.quantity = quantity;
        this.ceiling = ceiling;
        this.entityCode = entityCode;
        this.score = score;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getScore() {
        return score;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public CappedSpendLimitReviewStatus getStatus() {
        return status;
    }

    public void setStatus(CappedSpendLimitReviewStatus status) {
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

    public boolean canMoveTo(CappedSpendLimitReviewStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedSpendLimitReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped spend limit review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round((score - taxRate) * 100.0) / 100.0;
    }

    public CappedSpendLimitReview copy() {
        return new CappedSpendLimitReview(
                code,
                label,
                taxRate,
                source,
                quantity,
                ceiling,
                entityCode,
                score,
                durationMinutes,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
