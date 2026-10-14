package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.text.Text;

/** The record of a period close milestone and its current status. */
public final class PeriodCloseMilestone {
    private final String code;
    private final String title;
    private final int attempts;
    private final int durationMinutes;
    private int revision;
    private final boolean archived;
    private final int windowDays;
    private final double cost;
    private final String source;
    private final int bookingDate;
    private PeriodCloseMilestoneStatus status;

    public PeriodCloseMilestone(
            String code,
            String title,
            int attempts,
            int durationMinutes,
            int revision,
            boolean archived,
            int windowDays,
            double cost,
            String source,
            int bookingDate,
            PeriodCloseMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.durationMinutes = durationMinutes;
        this.revision = revision;
        this.archived = archived;
        this.windowDays = windowDays;
        this.cost = cost;
        this.source = source;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getCost() {
        return cost;
    }

    public String getSource() {
        return source;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public PeriodCloseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseMilestoneStatus status) {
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

    public boolean canMoveTo(PeriodCloseMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "period close milestone", code);
    }

    public double effectiveVolume() {
        return Math.round((double) revision * (double) windowDays * 100.0) / 100.0;
    }

    public PeriodCloseMilestone copy() {
        return new PeriodCloseMilestone(
                code,
                title,
                attempts,
                durationMinutes,
                revision,
                archived,
                windowDays,
                cost,
                source,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
