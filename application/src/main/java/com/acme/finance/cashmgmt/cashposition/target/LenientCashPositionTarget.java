package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.text.Text;

/** One lenient cash position target, with what the planners need to act on it. */
public final class LenientCashPositionTarget {
    private String code;
    private String label;
    private String invoiceRef;
    private double margin;
    private final int batchSize;
    private int retries;
    private final int capacity;
    private LenientCashPositionTargetStatus status;

    public LenientCashPositionTarget(
            String code,
            String label,
            String invoiceRef,
            double margin,
            int batchSize,
            int retries,
            int capacity,
            LenientCashPositionTargetStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.batchSize = batchSize;
        this.retries = retries;
        this.capacity = capacity;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getCapacity() {
        return capacity;
    }

    public LenientCashPositionTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCashPositionTargetStatus status) {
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

    public boolean canMoveTo(LenientCashPositionTargetStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LenientCashPositionTargetStatus.SCHEDULED || next == LenientCashPositionTargetStatus.COMPLETED;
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
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LenientCashPositionTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient cash position target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedLoad() {
        return Math.round((margin + (double) batchSize) * 100.0) / 100.0;
    }

    public LenientCashPositionTarget copy() {
        return new LenientCashPositionTarget(code, label, invoiceRef, margin, batchSize, retries, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
