package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;

/** A primary vendor spend slot as the vendor spend team keeps it. */
public final class PrimaryVendorSpendSlot {
    private final String code;
    private final String label;
    private final double floorValue;
    private final double maximum;
    private final int attempts;
    private PrimaryVendorSpendSlotStatus status;

    public PrimaryVendorSpendSlot(
            String code,
            String label,
            double floorValue,
            double maximum,
            int attempts,
            PrimaryVendorSpendSlotStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.maximum = maximum;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getAttempts() {
        return attempts;
    }

    public PrimaryVendorSpendSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryVendorSpendSlotStatus status) {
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

    public boolean canMoveTo(PrimaryVendorSpendSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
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
                return next == PrimaryVendorSpendSlotStatus.COMPLETED || next == PrimaryVendorSpendSlotStatus.CANCELLED;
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

    public void moveTo(PrimaryVendorSpendSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary vendor spend slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary vendor spend slot", code);
    }

    public double effectiveTotal() {
        return Math.round((maximum - (double) attempts) * 100.0) / 100.0;
    }

    public PrimaryVendorSpendSlot copy() {
        return new PrimaryVendorSpendSlot(code, label, floorValue, maximum, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
