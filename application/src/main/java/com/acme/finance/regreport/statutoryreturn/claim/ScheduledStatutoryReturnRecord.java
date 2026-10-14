package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;

/** A scheduled statutory return record as the statutory return team keeps it. */
public final class ScheduledStatutoryReturnRecord {
    private final String code;
    private final String title;
    private final double budget;
    private int startsAt;
    private final boolean active;
    private ScheduledStatutoryReturnRecordStatus status;

    public ScheduledStatutoryReturnRecord(
            String code,
            String title,
            double budget,
            int startsAt,
            boolean active,
            ScheduledStatutoryReturnRecordStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.startsAt = startsAt;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isActive() {
        return active;
    }

    public ScheduledStatutoryReturnRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledStatutoryReturnRecordStatus status) {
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

    public boolean canMoveTo(ScheduledStatutoryReturnRecordStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledStatutoryReturnRecordStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ScheduledStatutoryReturnRecordStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ScheduledStatutoryReturnRecordStatus.COMPLETED || next == ScheduledStatutoryReturnRecordStatus.CANCELLED;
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

    public void moveTo(ScheduledStatutoryReturnRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled statutory return record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scheduled statutory return record", code);
    }

    public double netExposure() {
        return Math.round((double) startsAt * budget * 100.0) / 100.0;
    }

    public ScheduledStatutoryReturnRecord copy() {
        return new ScheduledStatutoryReturnRecord(code, title, budget, startsAt, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
