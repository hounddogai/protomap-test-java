package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.text.Text;

/** A regional vendor spend milestone. Its code is unique within a tenant. */
public final class RegionalVendorSpendMilestone {
    private String code;
    private String name;
    private int capacity;
    private final boolean visible;
    private final double maximum;
    private RegionalVendorSpendMilestoneStatus status;

    public RegionalVendorSpendMilestone(
            String code,
            String name,
            int capacity,
            boolean visible,
            double maximum,
            RegionalVendorSpendMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.visible = visible;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMaximum() {
        return maximum;
    }

    public RegionalVendorSpendMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalVendorSpendMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalVendorSpendMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RegionalVendorSpendMilestoneStatus.GRANTED || next == RegionalVendorSpendMilestoneStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RegionalVendorSpendMilestoneStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalVendorSpendMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional vendor spend milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional vendor spend milestone", code);
    }

    public double effectiveVolume() {
        return Math.round((maximum + (double) capacity) * 100.0) / 100.0;
    }

    public RegionalVendorSpendMilestone copy() {
        return new RegionalVendorSpendMilestone(code, name, capacity, visible, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
