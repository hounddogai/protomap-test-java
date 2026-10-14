package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.text.Text;

/** A reconciliation estimate. Its code is unique within a tenant. */
public final class ReconciliationEstimate {
    private final String code;
    private final String label;
    private final int batchSize;
    private final int bookingDate;
    private final int tenorDays;
    private ReconciliationEstimateStatus status;

    public ReconciliationEstimate(
            String code,
            String label,
            int batchSize,
            int bookingDate,
            int tenorDays,
            ReconciliationEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.bookingDate = bookingDate;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public ReconciliationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationEstimateStatus status) {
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

    public boolean canMoveTo(ReconciliationEstimateStatus next) {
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
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ReconciliationEstimateStatus.CANCELLED;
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

    public void moveTo(ReconciliationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) bookingDate * (double) tenorDays * 100.0) / 100.0;
    }

    public ReconciliationEstimate copy() {
        return new ReconciliationEstimate(code, label, batchSize, bookingDate, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
