package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;

/** A sweep target. Its code is unique within a tenant. */
public final class SweepTarget {
    private final String code;
    private final String label;
    private final String category;
    private final String timezone;
    private final double floorValue;
    private SweepTargetStatus status;

    public SweepTarget(
            String code,
            String label,
            String category,
            String timezone,
            double floorValue,
            SweepTargetStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.timezone = timezone;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public SweepTargetStatus getStatus() {
        return status;
    }

    public void setStatus(SweepTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepTargetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SweepTargetStatus.VALIDATED || next == SweepTargetStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == SweepTargetStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == SweepTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SweepTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return floorValue;
    }

    public SweepTarget copy() {
        return new SweepTarget(code, label, category, timezone, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
