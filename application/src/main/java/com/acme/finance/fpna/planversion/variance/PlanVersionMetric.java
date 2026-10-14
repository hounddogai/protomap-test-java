package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.text.Text;

/** One plan version metric, with what the planners need to act on it. */
public final class PlanVersionMetric {
    private String code;
    private String label;
    private final String timezone;
    private String region;
    private final int valueDate;
    private final int attempts;
    private final boolean pinned;
    private final int capacity;
    private int revision;
    private final double cost;
    private PlanVersionMetricStatus status;

    public PlanVersionMetric(
            String code,
            String label,
            String timezone,
            String region,
            int valueDate,
            int attempts,
            boolean pinned,
            int capacity,
            int revision,
            double cost,
            PlanVersionMetricStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.region = region;
        this.valueDate = valueDate;
        this.attempts = attempts;
        this.pinned = pinned;
        this.capacity = capacity;
        this.revision = revision;
        this.cost = cost;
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

    public String getTimezone() {
        return timezone;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCost() {
        return cost;
    }

    public PlanVersionMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionMetricStatus status) {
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

    public boolean canMoveTo(PlanVersionMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PlanVersionMetricStatus.REVOKED || next == PlanVersionMetricStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "plan version metric", code);
    }

    public double adjustedValue() {
        return Math.round(((double) revision + cost) * 100.0) / 100.0;
    }

    public PlanVersionMetric copy() {
        return new PlanVersionMetric(
                code,
                label,
                timezone,
                region,
                valueDate,
                attempts,
                pinned,
                capacity,
                revision,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
