package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;

/** One adaptive driver baseline, with what the planners need to act on it. */
public final class AdaptiveDriverBaseline {
    private String code;
    private String label;
    private final boolean pinned;
    private final double principal;
    private final String unit;
    private final int capacity;
    private final double floorValue;
    private final boolean approved;
    private final String category;
    private AdaptiveDriverBaselineStatus status;

    public AdaptiveDriverBaseline(
            String code,
            String label,
            boolean pinned,
            double principal,
            String unit,
            int capacity,
            double floorValue,
            boolean approved,
            String category,
            AdaptiveDriverBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.principal = principal;
        this.unit = unit;
        this.capacity = capacity;
        this.floorValue = floorValue;
        this.approved = approved;
        this.category = category;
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

    public boolean isPinned() {
        return pinned;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getUnit() {
        return unit;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCategory() {
        return category;
    }

    public AdaptiveDriverBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveDriverBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveDriverBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AdaptiveDriverBaselineStatus.DONE;
            }
            case RUNNING -> {
                return next == AdaptiveDriverBaselineStatus.DONE || next == AdaptiveDriverBaselineStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveDriverBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive driver baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round((double) capacity * floorValue * 100.0) / 100.0;
    }

    public AdaptiveDriverBaseline copy() {
        return new AdaptiveDriverBaseline(
                code,
                label,
                pinned,
                principal,
                unit,
                capacity,
                floorValue,
                approved,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
