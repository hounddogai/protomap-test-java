package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;

/** A batched period close milestone. Its code is unique within a tenant. */
public final class BatchedPeriodCloseMilestone {
    private final String code;
    private final String title;
    private final int durationMinutes;
    private final boolean pinned;
    private final double margin;
    private final double interestRate;
    private BatchedPeriodCloseMilestoneStatus status;

    public BatchedPeriodCloseMilestone(
            String code,
            String title,
            int durationMinutes,
            boolean pinned,
            double margin,
            double interestRate,
            BatchedPeriodCloseMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.pinned = pinned;
        this.margin = margin;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMargin() {
        return margin;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public BatchedPeriodCloseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPeriodCloseMilestoneStatus status) {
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

    public boolean canMoveTo(BatchedPeriodCloseMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == BatchedPeriodCloseMilestoneStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == BatchedPeriodCloseMilestoneStatus.SUSPENDED || next == BatchedPeriodCloseMilestoneStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == BatchedPeriodCloseMilestoneStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedPeriodCloseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched period close milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((interestRate - (double) durationMinutes) * 100.0) / 100.0;
    }

    public BatchedPeriodCloseMilestone copy() {
        return new BatchedPeriodCloseMilestone(code, title, durationMinutes, pinned, margin, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
