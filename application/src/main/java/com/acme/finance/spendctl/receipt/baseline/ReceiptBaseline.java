package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.text.Text;

/** One receipt baseline, with what the planners need to act on it. */
public final class ReceiptBaseline {
    private final String code;
    private String label;
    private int retries;
    private int valueDate;
    private final int bookingDate;
    private double threshold;
    private final int capacity;
    private ReceiptBaselineStatus status;

    public ReceiptBaseline(
            String code,
            String label,
            int retries,
            int valueDate,
            int bookingDate,
            double threshold,
            int capacity,
            ReceiptBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.valueDate = valueDate;
        this.bookingDate = bookingDate;
        this.threshold = threshold;
        this.capacity = capacity;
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

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public ReceiptBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptBaselineStatus status) {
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

    public boolean canMoveTo(ReceiptBaselineStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ReceiptBaselineStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == ReceiptBaselineStatus.IN_PROGRESS || next == ReceiptBaselineStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ReceiptBaselineStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ReceiptBaselineStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round(((double) capacity - (double) valueDate) * 100.0) / 100.0;
    }

    public ReceiptBaseline copy() {
        return new ReceiptBaseline(code, label, retries, valueDate, bookingDate, threshold, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
