package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.text.Text;

/** One consolidation metric, with what the planners need to act on it. */
public final class ConsolidationMetric {
    private final String code;
    private final String title;
    private int priority;
    private int attempts;
    private final int bookingDate;
    private ConsolidationMetricStatus status;

    public ConsolidationMetric(
            String code,
            String title,
            int priority,
            int attempts,
            int bookingDate,
            ConsolidationMetricStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.attempts = attempts;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ConsolidationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationMetricStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ConsolidationMetricStatus.REOPENED;
            }
            case REOPENED -> {
                return next == ConsolidationMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) bookingDate * (double) attempts * 100.0) / 100.0;
    }

    public ConsolidationMetric copy() {
        return new ConsolidationMetric(code, title, priority, attempts, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
