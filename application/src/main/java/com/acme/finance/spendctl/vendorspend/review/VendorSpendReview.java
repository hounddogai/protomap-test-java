package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend review and its current status. */
public final class VendorSpendReview {
    private String code;
    private final String label;
    private final double rate;
    private final String counterparty;
    private int attempts;
    private final double discount;
    private final double maximum;
    private VendorSpendReviewStatus status;

    public VendorSpendReview(
            String code,
            String label,
            double rate,
            String counterparty,
            int attempts,
            double discount,
            double maximum,
            VendorSpendReviewStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.counterparty = counterparty;
        this.attempts = attempts;
        this.discount = discount;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMaximum() {
        return maximum;
    }

    public VendorSpendReviewStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendReviewStatus status) {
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

    public boolean canMoveTo(VendorSpendReviewStatus next) {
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
                return next == VendorSpendReviewStatus.REOPENED;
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
                return next == VendorSpendReviewStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round((rate + (double) attempts) * 100.0) / 100.0;
    }

    public VendorSpendReview copy() {
        return new VendorSpendReview(code, label, rate, counterparty, attempts, discount, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
