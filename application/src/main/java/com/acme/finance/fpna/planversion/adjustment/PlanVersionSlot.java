package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a plan version slot and its current status. */
public final class PlanVersionSlot {
    private String code;
    private String label;
    private String invoiceRef;
    private double margin;
    private final double floorValue;
    private PlanVersionSlotStatus status;

    public PlanVersionSlot(
            String code,
            String label,
            String invoiceRef,
            double margin,
            double floorValue,
            PlanVersionSlotStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.floorValue = floorValue;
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

    public double getFloorValue() {
        return floorValue;
    }

    public PlanVersionSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionSlotStatus status) {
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

    public boolean canMoveTo(PlanVersionSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PlanVersionSlotStatus.SUSPENDED || next == PlanVersionSlotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PlanVersionSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "plan version slot", code);
    }

    public double weightedLoad() {
        return Math.round((floorValue - margin) * 100.0) / 100.0;
    }

    public PlanVersionSlot copy() {
        return new PlanVersionSlot(code, label, invoiceRef, margin, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
