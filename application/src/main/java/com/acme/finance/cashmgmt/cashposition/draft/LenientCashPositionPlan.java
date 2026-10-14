package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.text.Text;

/** The record of a lenient cash position plan and its current status. */
public final class LenientCashPositionPlan {
    private final String code;
    private final String title;
    private final int capacity;
    private int revision;
    private final int retries;
    private final double approvalLimit;
    private final int durationMinutes;
    private final String unit;
    private LenientCashPositionPlanStatus status;

    public LenientCashPositionPlan(
            String code,
            String title,
            int capacity,
            int revision,
            int retries,
            double approvalLimit,
            int durationMinutes,
            String unit,
            LenientCashPositionPlanStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.revision = revision;
        this.retries = retries;
        this.approvalLimit = approvalLimit;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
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

    public int getRetries() {
        return retries;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public LenientCashPositionPlanStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCashPositionPlanStatus status) {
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

    public boolean canMoveTo(LenientCashPositionPlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientCashPositionPlanStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LenientCashPositionPlanStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LenientCashPositionPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient cash position plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) retries - (double) capacity) * 100.0) / 100.0;
    }

    public LenientCashPositionPlan copy() {
        return new LenientCashPositionPlan(
                code,
                title,
                capacity,
                revision,
                retries,
                approvalLimit,
                durationMinutes,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
