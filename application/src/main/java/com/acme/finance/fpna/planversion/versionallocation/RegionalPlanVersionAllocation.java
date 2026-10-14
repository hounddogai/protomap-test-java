package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;

/** One regional plan version allocation, with what the planners need to act on it. */
public final class RegionalPlanVersionAllocation {
    private final String code;
    private final String label;
    private final int priority;
    private final String description;
    private final double weight;
    private int startsAt;
    private final int attempts;
    private final String timezone;
    private final double exposure;
    private RegionalPlanVersionAllocationStatus status;

    public RegionalPlanVersionAllocation(
            String code,
            String label,
            int priority,
            String description,
            double weight,
            int startsAt,
            int attempts,
            String timezone,
            double exposure,
            RegionalPlanVersionAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.description = description;
        this.weight = weight;
        this.startsAt = startsAt;
        this.attempts = attempts;
        this.timezone = timezone;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public double getWeight() {
        return weight;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getExposure() {
        return exposure;
    }

    public RegionalPlanVersionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPlanVersionAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalPlanVersionAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RegionalPlanVersionAllocationStatus.REJECTED || next == RegionalPlanVersionAllocationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == RegionalPlanVersionAllocationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RegionalPlanVersionAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RegionalPlanVersionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional plan version allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "regional plan version allocation", code);
    }

    public double effectiveTotal() {
        return Math.round((weight + (double) priority) * 100.0) / 100.0;
    }

    public RegionalPlanVersionAllocation copy() {
        return new RegionalPlanVersionAllocation(
                code,
                label,
                priority,
                description,
                weight,
                startsAt,
                attempts,
                timezone,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
