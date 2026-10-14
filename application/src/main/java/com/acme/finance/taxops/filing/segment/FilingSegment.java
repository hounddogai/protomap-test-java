package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;

/** A filing segment as the filing team keeps it. */
public final class FilingSegment {
    private final String code;
    private final String title;
    private final String currency;
    private final String channel;
    private final double floorValue;
    private final String contactEmail;
    private final int batchSize;
    private final int sequence;
    private final int attempts;
    private int endsAt;
    private FilingSegmentStatus status;

    public FilingSegment(
            String code,
            String title,
            String currency,
            String channel,
            double floorValue,
            String contactEmail,
            int batchSize,
            int sequence,
            int attempts,
            int endsAt,
            FilingSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.channel = channel;
        this.floorValue = floorValue;
        this.contactEmail = contactEmail;
        this.batchSize = batchSize;
        this.sequence = sequence;
        this.attempts = attempts;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getChannel() {
        return channel;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getSequence() {
        return sequence;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public FilingSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(FilingSegmentStatus status) {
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

    public boolean canMoveTo(FilingSegmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FilingSegmentStatus.DONE;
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

    public void moveTo(FilingSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) sequence - (double) batchSize) * 100.0) / 100.0;
    }

    public FilingSegment copy() {
        return new FilingSegment(
                code,
                title,
                currency,
                channel,
                floorValue,
                contactEmail,
                batchSize,
                sequence,
                attempts,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
