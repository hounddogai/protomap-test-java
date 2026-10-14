package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.text.Text;

/** A vendor spend threshold. Its code is unique within a tenant. */
public final class VendorSpendThreshold {
    private final String code;
    private final String name;
    private final int capacity;
    private final boolean active;
    private final String label;
    private final int quantity;
    private final int durationMinutes;
    private int createdAt;
    private VendorSpendThresholdStatus status;

    public VendorSpendThreshold(
            String code,
            String name,
            int capacity,
            boolean active,
            String label,
            int quantity,
            int durationMinutes,
            int createdAt,
            VendorSpendThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.active = active;
        this.label = label;
        this.quantity = quantity;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isActive() {
        return active;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public VendorSpendThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendThresholdStatus status) {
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

    public boolean canMoveTo(VendorSpendThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == VendorSpendThresholdStatus.IN_PROGRESS || next == VendorSpendThresholdStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == VendorSpendThresholdStatus.IN_PROGRESS || next == VendorSpendThresholdStatus.CANCELLED;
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
                return next == VendorSpendThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) durationMinutes - (double) createdAt) * 100.0) / 100.0;
    }

    public VendorSpendThreshold copy() {
        return new VendorSpendThreshold(
                code,
                name,
                capacity,
                active,
                label,
                quantity,
                durationMinutes,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
