package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;

/** The record of a variance draft and its current status. */
public final class VarianceDraft {
    private final String code;
    private final String name;
    private final double taxRate;
    private final double interestRate;
    private final String invoiceRef;
    private final double margin;
    private final int capacity;
    private VarianceDraftStatus status;

    public VarianceDraft(
            String code,
            String name,
            double taxRate,
            double interestRate,
            String invoiceRef,
            double margin,
            int capacity,
            VarianceDraftStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public int getCapacity() {
        return capacity;
    }

    public VarianceDraftStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceDraftStatus next) {
        switch (status) {
            case IDLE -> {
                return next == VarianceDraftStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == VarianceDraftStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(VarianceDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round((double) capacity * interestRate * 100.0) / 100.0;
    }

    public VarianceDraft copy() {
        return new VarianceDraft(code, name, taxRate, interestRate, invoiceRef, margin, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
