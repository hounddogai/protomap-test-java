package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.text.Text;

/** A accrual review. Its code is unique within a tenant. */
public final class AccrualReview {
    private final String code;
    private String title;
    private final double weight;
    private double threshold;
    private String externalRef;
    private final double taxRate;
    private AccrualReviewStatus status;

    public AccrualReview(
            String code,
            String title,
            double weight,
            double threshold,
            String externalRef,
            double taxRate,
            AccrualReviewStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.threshold = threshold;
        this.externalRef = externalRef;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getWeight() {
        return weight;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public AccrualReviewStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualReviewStatus status) {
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

    public boolean canMoveTo(AccrualReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AccrualReviewStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AccrualReviewStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AccrualReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(weight * taxRate * 100.0) / 100.0;
    }

    public AccrualReview copy() {
        return new AccrualReview(code, title, weight, threshold, externalRef, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
