package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.text.Text;

/** One renewal review, with what the planners need to act on it. */
public final class RenewalReview {
    private final String code;
    private final String title;
    private final int quantity;
    private final String name;
    private int revision;
    private final double maximum;
    private final double amount;
    private final String notes;
    private final boolean pinned;
    private final int attempts;
    private final boolean visible;
    private RenewalReviewStatus status;

    public RenewalReview(
            String code,
            String title,
            int quantity,
            String name,
            int revision,
            double maximum,
            double amount,
            String notes,
            boolean pinned,
            int attempts,
            boolean visible,
            RenewalReviewStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.name = name;
        this.revision = revision;
        this.maximum = maximum;
        this.amount = amount;
        this.notes = notes;
        this.pinned = pinned;
        this.attempts = attempts;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getName() {
        return name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getAmount() {
        return amount;
    }

    public String getNotes() {
        return notes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isVisible() {
        return visible;
    }

    public RenewalReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalReviewStatus status) {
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

    public boolean canMoveTo(RenewalReviewStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RenewalReviewStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RenewalReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "renewal review", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) attempts + (double) quantity) * 100.0) / 100.0;
    }

    public RenewalReview copy() {
        return new RenewalReview(
                code,
                title,
                quantity,
                name,
                revision,
                maximum,
                amount,
                notes,
                pinned,
                attempts,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
