package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.text.Text;

/** The record of a elimination policy and its current status. */
public final class EliminationPolicy {
    private final String code;
    private final String name;
    private int createdAt;
    private final int capacity;
    private final int durationMinutes;
    private EliminationPolicyStatus status;

    public EliminationPolicy(
            String code,
            String name,
            int createdAt,
            int capacity,
            int durationMinutes,
            EliminationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.capacity = capacity;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public EliminationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationPolicyStatus status) {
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

    public boolean canMoveTo(EliminationPolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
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
                return next == EliminationPolicyStatus.COMPLETED || next == EliminationPolicyStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == EliminationPolicyStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(EliminationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) capacity - (double) durationMinutes) * 100.0) / 100.0;
    }

    public EliminationPolicy copy() {
        return new EliminationPolicy(code, name, createdAt, capacity, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
