package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.text.Text;

/** One statutory return batch, with what the planners need to act on it. */
public final class StatutoryReturnBatch {
    private final String code;
    private final String name;
    private final int batchSize;
    private final double minimum;
    private final int bookingDate;
    private final double threshold;
    private final double taxRate;
    private final int quantity;
    private StatutoryReturnBatchStatus status;

    public StatutoryReturnBatch(
            String code,
            String name,
            int batchSize,
            double minimum,
            int bookingDate,
            double threshold,
            double taxRate,
            int quantity,
            StatutoryReturnBatchStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.minimum = minimum;
        this.bookingDate = bookingDate;
        this.threshold = threshold;
        this.taxRate = taxRate;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public StatutoryReturnBatchStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnBatchStatus status) {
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

    public boolean canMoveTo(StatutoryReturnBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StatutoryReturnBatchStatus.APPROVED;
            }
            case APPROVED -> {
                return next == StatutoryReturnBatchStatus.REJECTED || next == StatutoryReturnBatchStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round((minimum - taxRate) * 100.0) / 100.0;
    }

    public StatutoryReturnBatch copy() {
        return new StatutoryReturnBatch(
                code,
                name,
                batchSize,
                minimum,
                bookingDate,
                threshold,
                taxRate,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
