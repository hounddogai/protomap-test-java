package com.acme.finance.regreport.submission.digest;

import com.acme.finance.kit.text.Text;

/** A submission digest. Its code is unique within a tenant. */
public final class SubmissionDigest {
    private final String code;
    private final String title;
    private final boolean approved;
    private final int attempts;
    private final String channel;
    private final int bookingDate;
    private final int tenorDays;
    private SubmissionDigestStatus status;

    public SubmissionDigest(
            String code,
            String title,
            boolean approved,
            int attempts,
            String channel,
            int bookingDate,
            int tenorDays,
            SubmissionDigestStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.attempts = attempts;
        this.channel = channel;
        this.bookingDate = bookingDate;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getChannel() {
        return channel;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public SubmissionDigestStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionDigestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SubmissionDigestStatus.STOPPED;
            }
            case WARMING -> {
                return next == SubmissionDigestStatus.READY || next == SubmissionDigestStatus.STOPPED;
            }
            case READY -> {
                return next == SubmissionDigestStatus.DRAINING || next == SubmissionDigestStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "submission digest", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) attempts + (double) bookingDate) * 100.0) / 100.0;
    }

    public SubmissionDigest copy() {
        return new SubmissionDigest(code, title, approved, attempts, channel, bookingDate, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
