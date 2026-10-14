package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.text.Text;

/** A tiered performance obligation review. Its code is unique within a tenant. */
public final class TieredPerformanceObligationReview {
    private final String code;
    private String title;
    private final double margin;
    private final int bookingDate;
    private String notes;
    private final boolean pinned;
    private String phone;
    private final String ownerId;
    private TieredPerformanceObligationReviewStatus status;

    public TieredPerformanceObligationReview(
            String code,
            String title,
            double margin,
            int bookingDate,
            String notes,
            boolean pinned,
            String phone,
            String ownerId,
            TieredPerformanceObligationReviewStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.bookingDate = bookingDate;
        this.notes = notes;
        this.pinned = pinned;
        this.phone = phone;
        this.ownerId = ownerId;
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

    public double getMargin() {
        return margin;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public TieredPerformanceObligationReviewStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPerformanceObligationReviewStatus status) {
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

    public boolean canMoveTo(TieredPerformanceObligationReviewStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == TieredPerformanceObligationReviewStatus.RESOLVED || next == TieredPerformanceObligationReviewStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == TieredPerformanceObligationReviewStatus.REOPENED || next == TieredPerformanceObligationReviewStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == TieredPerformanceObligationReviewStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TieredPerformanceObligationReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered performance obligation review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) bookingDate - margin) * 100.0) / 100.0;
    }

    public TieredPerformanceObligationReview copy() {
        return new TieredPerformanceObligationReview(
                code,
                title,
                margin,
                bookingDate,
                notes,
                pinned,
                phone,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
