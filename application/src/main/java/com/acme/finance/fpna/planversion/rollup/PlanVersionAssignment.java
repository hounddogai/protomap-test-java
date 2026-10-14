package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.text.Text;

/** A plan version assignment as the plan version team keeps it. */
public final class PlanVersionAssignment {
    private final String code;
    private String label;
    private int limit;
    private int durationMinutes;
    private final int retries;
    private PlanVersionAssignmentStatus status;

    public PlanVersionAssignment(
            String code,
            String label,
            int limit,
            int durationMinutes,
            int retries,
            PlanVersionAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.durationMinutes = durationMinutes;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getRetries() {
        return retries;
    }

    public PlanVersionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PlanVersionAssignmentStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PlanVersionAssignmentStatus.DRAINING || next == PlanVersionAssignmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PlanVersionAssignmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedLoad() {
        return Math.round(((double) retries + (double) durationMinutes) * 100.0) / 100.0;
    }

    public PlanVersionAssignment copy() {
        return new PlanVersionAssignment(code, label, limit, durationMinutes, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
