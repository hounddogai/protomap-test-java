package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.text.Text;

/** One allocation review, with what the planners need to act on it. */
public final class AllocationReview {
    private final String code;
    private String title;
    private int bookingDate;
    private final String name;
    private int expiresAt;
    private final boolean pinned;
    private AllocationReviewStatus status;

    public AllocationReview(
            String code,
            String title,
            int bookingDate,
            String name,
            int expiresAt,
            boolean pinned,
            AllocationReviewStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.name = name;
        this.expiresAt = expiresAt;
        this.pinned = pinned;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public AllocationReviewStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationReviewStatus status) {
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

    public boolean canMoveTo(AllocationReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AllocationReviewStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round(((double) expiresAt + (double) bookingDate) * 100.0) / 100.0;
    }

    public AllocationReview copy() {
        return new AllocationReview(code, title, bookingDate, name, expiresAt, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
