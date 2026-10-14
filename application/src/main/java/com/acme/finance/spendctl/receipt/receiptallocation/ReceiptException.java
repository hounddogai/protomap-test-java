package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.text.Text;

/** A receipt exception. Its code is unique within a tenant. */
public final class ReceiptException {
    private final String code;
    private final String label;
    private final double exposure;
    private final String fiscalPeriod;
    private final int retries;
    private final int quantity;
    private final String reviewer;
    private final double ratio;
    private final double maximum;
    private final int capacity;
    private ReceiptExceptionStatus status;

    public ReceiptException(
            String code,
            String label,
            double exposure,
            String fiscalPeriod,
            int retries,
            int quantity,
            String reviewer,
            double ratio,
            double maximum,
            int capacity,
            ReceiptExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.fiscalPeriod = fiscalPeriod;
        this.retries = retries;
        this.quantity = quantity;
        this.reviewer = reviewer;
        this.ratio = ratio;
        this.maximum = maximum;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getRetries() {
        return retries;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getCapacity() {
        return capacity;
    }

    public ReceiptExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptExceptionStatus status) {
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

    public boolean canMoveTo(ReceiptExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ReceiptExceptionStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ReceiptExceptionStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "receipt exception", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) capacity + exposure) * 100.0) / 100.0;
    }

    public ReceiptException copy() {
        return new ReceiptException(
                code,
                label,
                exposure,
                fiscalPeriod,
                retries,
                quantity,
                reviewer,
                ratio,
                maximum,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
