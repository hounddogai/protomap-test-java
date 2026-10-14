package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.text.Text;

/** One weighted plan version segment, with what the planners need to act on it. */
public final class WeightedPlanVersionSegment {
    private final String code;
    private final String name;
    private final int retries;
    private final double minimum;
    private final boolean visible;
    private final double floorValue;
    private final int durationMinutes;
    private WeightedPlanVersionSegmentStatus status;

    public WeightedPlanVersionSegment(
            String code,
            String name,
            int retries,
            double minimum,
            boolean visible,
            double floorValue,
            int durationMinutes,
            WeightedPlanVersionSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.minimum = minimum;
        this.visible = visible;
        this.floorValue = floorValue;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public WeightedPlanVersionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPlanVersionSegmentStatus status) {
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

    public boolean canMoveTo(WeightedPlanVersionSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedPlanVersionSegmentStatus.SCHEDULED || next == WeightedPlanVersionSegmentStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == WeightedPlanVersionSegmentStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == WeightedPlanVersionSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPlanVersionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted plan version segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted plan version segment", code);
    }

    public double weightedVolume() {
        return Math.round(((double) retries - minimum) * 100.0) / 100.0;
    }

    public WeightedPlanVersionSegment copy() {
        return new WeightedPlanVersionSegment(
                code,
                name,
                retries,
                minimum,
                visible,
                floorValue,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
