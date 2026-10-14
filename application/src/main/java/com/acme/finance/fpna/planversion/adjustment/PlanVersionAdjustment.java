package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a plan version adjustment and its current status. */
public final class PlanVersionAdjustment {
    private final String code;
    private final String name;
    private final double amount;
    private final int quantity;
    private final String invoiceRef;
    private int revision;
    private final String description;
    private final double minimum;
    private final String region;
    private final boolean archived;
    private final String externalRef;
    private PlanVersionAdjustmentStatus status;

    public PlanVersionAdjustment(
            String code,
            String name,
            double amount,
            int quantity,
            String invoiceRef,
            int revision,
            String description,
            double minimum,
            String region,
            boolean archived,
            String externalRef,
            PlanVersionAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.quantity = quantity;
        this.invoiceRef = invoiceRef;
        this.revision = revision;
        this.description = description;
        this.minimum = minimum;
        this.region = region;
        this.archived = archived;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PlanVersionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionAdjustmentStatus status) {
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

    public boolean canMoveTo(PlanVersionAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PlanVersionAdjustmentStatus.DRAINING || next == PlanVersionAdjustmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PlanVersionAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "plan version adjustment", code);
    }

    public double weightedValue() {
        return Math.round((minimum - (double) quantity) * 100.0) / 100.0;
    }

    public PlanVersionAdjustment copy() {
        return new PlanVersionAdjustment(
                code,
                name,
                amount,
                quantity,
                invoiceRef,
                revision,
                description,
                minimum,
                region,
                archived,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
