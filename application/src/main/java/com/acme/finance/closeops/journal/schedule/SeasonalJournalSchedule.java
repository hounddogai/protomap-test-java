package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal journal schedule and its current status. */
public final class SeasonalJournalSchedule {
    private final String code;
    private final String name;
    private final double ratio;
    private final boolean active;
    private final double maximum;
    private final String reviewer;
    private final int attempts;
    private final int retries;
    private int revision;
    private final int capacity;
    private SeasonalJournalScheduleStatus status;

    public SeasonalJournalSchedule(
            String code,
            String name,
            double ratio,
            boolean active,
            double maximum,
            String reviewer,
            int attempts,
            int retries,
            int revision,
            int capacity,
            SeasonalJournalScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.active = active;
        this.maximum = maximum;
        this.reviewer = reviewer;
        this.attempts = attempts;
        this.retries = retries;
        this.revision = revision;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isActive() {
        return active;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getRetries() {
        return retries;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCapacity() {
        return capacity;
    }

    public SeasonalJournalScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalJournalScheduleStatus status) {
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

    public boolean canMoveTo(SeasonalJournalScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SeasonalJournalScheduleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalJournalScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal journal schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round(((double) revision - (double) retries) * 100.0) / 100.0;
    }

    public SeasonalJournalSchedule copy() {
        return new SeasonalJournalSchedule(
                code,
                name,
                ratio,
                active,
                maximum,
                reviewer,
                attempts,
                retries,
                revision,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
