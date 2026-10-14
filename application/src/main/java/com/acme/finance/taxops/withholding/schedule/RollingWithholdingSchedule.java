package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a rolling withholding schedule and its current status. */
public final class RollingWithholdingSchedule {
    private final String code;
    private final String title;
    private final int sequence;
    private final boolean approved;
    private final int limit;
    private final String description;
    private final double score;
    private final double ceiling;
    private final int capacity;
    private final int windowDays;
    private RollingWithholdingScheduleStatus status;

    public RollingWithholdingSchedule(
            String code,
            String title,
            int sequence,
            boolean approved,
            int limit,
            String description,
            double score,
            double ceiling,
            int capacity,
            int windowDays,
            RollingWithholdingScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.approved = approved;
        this.limit = limit;
        this.description = description;
        this.score = score;
        this.ceiling = ceiling;
        this.capacity = capacity;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public String getDescription() {
        return description;
    }

    public double getScore() {
        return score;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public RollingWithholdingScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(RollingWithholdingScheduleStatus status) {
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

    public boolean canMoveTo(RollingWithholdingScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RollingWithholdingScheduleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == RollingWithholdingScheduleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingWithholdingScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling withholding schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round((double) capacity * score * 100.0) / 100.0;
    }

    public RollingWithholdingSchedule copy() {
        return new RollingWithholdingSchedule(
                code,
                title,
                sequence,
                approved,
                limit,
                description,
                score,
                ceiling,
                capacity,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
