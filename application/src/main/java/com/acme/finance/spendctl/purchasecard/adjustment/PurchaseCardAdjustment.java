package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.text.Text;

/** A purchase card adjustment. Its code is unique within a tenant. */
public final class PurchaseCardAdjustment {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final int batchSize;
    private final String invoiceRef;
    private final int graceDays;
    private final double weight;
    private PurchaseCardAdjustmentStatus status;

    public PurchaseCardAdjustment(
            String code,
            String name,
            int durationMinutes,
            int batchSize,
            String invoiceRef,
            int graceDays,
            double weight,
            PurchaseCardAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.batchSize = batchSize;
        this.invoiceRef = invoiceRef;
        this.graceDays = graceDays;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getWeight() {
        return weight;
    }

    public PurchaseCardAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardAdjustmentStatus status) {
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

    public boolean canMoveTo(PurchaseCardAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PurchaseCardAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "purchase card adjustment", code);
    }

    public double netExposure() {
        return Math.round((double) durationMinutes * weight * 100.0) / 100.0;
    }

    public PurchaseCardAdjustment copy() {
        return new PurchaseCardAdjustment(
                code,
                name,
                durationMinutes,
                batchSize,
                invoiceRef,
                graceDays,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
