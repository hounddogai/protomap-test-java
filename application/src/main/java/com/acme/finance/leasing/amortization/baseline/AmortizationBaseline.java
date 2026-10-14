package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;

/** One amortization baseline, with what the planners need to act on it. */
public final class AmortizationBaseline {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final int batchSize;
    private final int capacity;
    private final double ceiling;
    private final boolean archived;
    private final String unit;
    private AmortizationBaselineStatus status;

    public AmortizationBaseline(
            String code,
            String label,
            String invoiceRef,
            int batchSize,
            int capacity,
            double ceiling,
            boolean archived,
            String unit,
            AmortizationBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.batchSize = batchSize;
        this.capacity = capacity;
        this.ceiling = ceiling;
        this.archived = archived;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getUnit() {
        return unit;
    }

    public AmortizationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AmortizationBaselineStatus.PENDING || next == AmortizationBaselineStatus.ACTIVE;
            }
            case PENDING -> {
                return next == AmortizationBaselineStatus.ACTIVE || next == AmortizationBaselineStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AmortizationBaselineStatus.SUSPENDED || next == AmortizationBaselineStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AmortizationBaselineStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "amortization baseline", code);
    }

    public double adjustedLoad() {
        return Math.round(ceiling * (double) batchSize * 100.0) / 100.0;
    }

    public AmortizationBaseline copy() {
        return new AmortizationBaseline(code, label, invoiceRef, batchSize, capacity, ceiling, archived, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
