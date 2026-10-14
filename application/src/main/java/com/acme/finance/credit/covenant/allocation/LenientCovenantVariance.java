package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.text.Text;

/** One lenient covenant variance, with what the planners need to act on it. */
public final class LenientCovenantVariance {
    private final String code;
    private final String label;
    private final int bookingDate;
    private final double taxRate;
    private final String ownerId;
    private final String title;
    private final int quantity;
    private final double ceiling;
    private final double score;
    private final String fiscalPeriod;
    private LenientCovenantVarianceStatus status;

    public LenientCovenantVariance(
            String code,
            String label,
            int bookingDate,
            double taxRate,
            String ownerId,
            String title,
            int quantity,
            double ceiling,
            double score,
            String fiscalPeriod,
            LenientCovenantVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.taxRate = taxRate;
        this.ownerId = ownerId;
        this.title = title;
        this.quantity = quantity;
        this.ceiling = ceiling;
        this.score = score;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getScore() {
        return score;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public LenientCovenantVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCovenantVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientCovenantVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LenientCovenantVarianceStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LenientCovenantVarianceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientCovenantVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient covenant variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient covenant variance", code);
    }

    public double effectiveExposure() {
        return Math.round((double) quantity * score * 100.0) / 100.0;
    }

    public LenientCovenantVariance copy() {
        return new LenientCovenantVariance(
                code,
                label,
                bookingDate,
                taxRate,
                ownerId,
                title,
                quantity,
                ceiling,
                score,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
