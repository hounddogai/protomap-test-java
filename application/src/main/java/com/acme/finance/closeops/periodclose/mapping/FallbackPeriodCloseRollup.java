package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;

/** A fallback period close rollup as the period close team keeps it. */
public final class FallbackPeriodCloseRollup {
    private final String code;
    private final String label;
    private final double rate;
    private final boolean archived;
    private final double score;
    private final int bookingDate;
    private final String source;
    private final String summary;
    private final double threshold;
    private final String timezone;
    private final String segment;
    private FallbackPeriodCloseRollupStatus status;

    public FallbackPeriodCloseRollup(
            String code,
            String label,
            double rate,
            boolean archived,
            double score,
            int bookingDate,
            String source,
            String summary,
            double threshold,
            String timezone,
            String segment,
            FallbackPeriodCloseRollupStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.archived = archived;
        this.score = score;
        this.bookingDate = bookingDate;
        this.source = source;
        this.summary = summary;
        this.threshold = threshold;
        this.timezone = timezone;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getScore() {
        return score;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSource() {
        return source;
    }

    public String getSummary() {
        return summary;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getSegment() {
        return segment;
    }

    public FallbackPeriodCloseRollupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPeriodCloseRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackPeriodCloseRollupStatus next) {
        switch (status) {
            case NEW -> {
                return next == FallbackPeriodCloseRollupStatus.DONE || next == FallbackPeriodCloseRollupStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackPeriodCloseRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback period close rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round((score - (double) bookingDate) * 100.0) / 100.0;
    }

    public FallbackPeriodCloseRollup copy() {
        return new FallbackPeriodCloseRollup(
                code,
                label,
                rate,
                archived,
                score,
                bookingDate,
                source,
                summary,
                threshold,
                timezone,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
