package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a default submission segment and its current status. */
public final class DefaultSubmissionSegment {
    private final String code;
    private String title;
    private final int attempts;
    private final String summary;
    private final String fiscalPeriod;
    private final double rate;
    private final String segment;
    private int quantity;
    private final int sequence;
    private int startsAt;
    private final double maximum;
    private DefaultSubmissionSegmentStatus status;

    public DefaultSubmissionSegment(
            String code,
            String title,
            int attempts,
            String summary,
            String fiscalPeriod,
            double rate,
            String segment,
            int quantity,
            int sequence,
            int startsAt,
            double maximum,
            DefaultSubmissionSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.summary = summary;
        this.fiscalPeriod = fiscalPeriod;
        this.rate = rate;
        this.segment = segment;
        this.quantity = quantity;
        this.sequence = sequence;
        this.startsAt = startsAt;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSummary() {
        return summary;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getSequence() {
        return sequence;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public DefaultSubmissionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSubmissionSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultSubmissionSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultSubmissionSegmentStatus.PUBLISHED || next == DefaultSubmissionSegmentStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultSubmissionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default submission segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default submission segment", code);
    }

    public double projectedValue() {
        return Math.round(((double) quantity - (double) startsAt) * 100.0) / 100.0;
    }

    public DefaultSubmissionSegment copy() {
        return new DefaultSubmissionSegment(
                code,
                title,
                attempts,
                summary,
                fiscalPeriod,
                rate,
                segment,
                quantity,
                sequence,
                startsAt,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
