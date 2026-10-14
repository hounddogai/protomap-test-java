package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.text.Text;

/** One credit line segment, with what the planners need to act on it. */
public final class CreditLineSegment {
    private final String code;
    private final String title;
    private int expiresAt;
    private final double score;
    private final int bookingDate;
    private CreditLineSegmentStatus status;

    public CreditLineSegment(
            String code,
            String title,
            int expiresAt,
            double score,
            int bookingDate,
            CreditLineSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.score = score;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getScore() {
        return score;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public CreditLineSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CreditLineSegmentStatus.REVOKED || next == CreditLineSegmentStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CreditLineSegmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "credit line segment", code);
    }

    public double effectiveValue() {
        return Math.round((score - (double) expiresAt) * 100.0) / 100.0;
    }

    public CreditLineSegment copy() {
        return new CreditLineSegment(code, title, expiresAt, score, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
