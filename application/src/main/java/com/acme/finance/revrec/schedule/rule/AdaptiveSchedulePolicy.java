package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;

/** A adaptive schedule policy. Its code is unique within a tenant. */
public final class AdaptiveSchedulePolicy {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final String entityCode;
    private final double minimum;
    private final int capacity;
    private final String ownerId;
    private AdaptiveSchedulePolicyStatus status;

    public AdaptiveSchedulePolicy(
            String code,
            String label,
            boolean pinned,
            String entityCode,
            double minimum,
            int capacity,
            String ownerId,
            AdaptiveSchedulePolicyStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.entityCode = entityCode;
        this.minimum = minimum;
        this.capacity = capacity;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public AdaptiveSchedulePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSchedulePolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveSchedulePolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AdaptiveSchedulePolicyStatus.ACTIVE || next == AdaptiveSchedulePolicyStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSchedulePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive schedule policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedValue() {
        return Math.round((minimum - (double) capacity) * 100.0) / 100.0;
    }

    public AdaptiveSchedulePolicy copy() {
        return new AdaptiveSchedulePolicy(code, label, pinned, entityCode, minimum, capacity, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
