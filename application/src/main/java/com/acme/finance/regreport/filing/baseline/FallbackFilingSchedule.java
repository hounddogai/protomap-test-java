package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;

/** A fallback filing schedule as the filing team keeps it. */
public final class FallbackFilingSchedule {
    private final String code;
    private final String name;
    private String summary;
    private final int priority;
    private int createdAt;
    private final boolean approved;
    private FallbackFilingScheduleStatus status;

    public FallbackFilingSchedule(
            String code,
            String name,
            String summary,
            int priority,
            int createdAt,
            boolean approved,
            FallbackFilingScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.priority = priority;
        this.createdAt = createdAt;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getPriority() {
        return priority;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public FallbackFilingScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackFilingScheduleStatus status) {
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

    public boolean canMoveTo(FallbackFilingScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == FallbackFilingScheduleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackFilingScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback filing schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) createdAt + (double) priority) * 100.0) / 100.0;
    }

    public FallbackFilingSchedule copy() {
        return new FallbackFilingSchedule(code, name, summary, priority, createdAt, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
