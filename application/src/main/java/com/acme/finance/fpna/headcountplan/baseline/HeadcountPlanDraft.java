package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;

/** One headcount plan draft, with what the planners need to act on it. */
public final class HeadcountPlanDraft {
    private final String code;
    private final String title;
    private int version;
    private final String counterparty;
    private final int attempts;
    private final int bookingDate;
    private final double ceiling;
    private final int windowDays;
    private final boolean pinned;
    private final String phone;
    private final double score;
    private HeadcountPlanDraftStatus status;

    public HeadcountPlanDraft(
            String code,
            String title,
            int version,
            String counterparty,
            int attempts,
            int bookingDate,
            double ceiling,
            int windowDays,
            boolean pinned,
            String phone,
            double score,
            HeadcountPlanDraftStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.counterparty = counterparty;
        this.attempts = attempts;
        this.bookingDate = bookingDate;
        this.ceiling = ceiling;
        this.windowDays = windowDays;
        this.pinned = pinned;
        this.phone = phone;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getPhone() {
        return phone;
    }

    public double getScore() {
        return score;
    }

    public HeadcountPlanDraftStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == HeadcountPlanDraftStatus.ACTIVE;
            }
            case PENDING -> {
                return next == HeadcountPlanDraftStatus.SUSPENDED || next == HeadcountPlanDraftStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == HeadcountPlanDraftStatus.SUSPENDED || next == HeadcountPlanDraftStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) bookingDate * (double) windowDays * 100.0) / 100.0;
    }

    public HeadcountPlanDraft copy() {
        return new HeadcountPlanDraft(
                code,
                title,
                version,
                counterparty,
                attempts,
                bookingDate,
                ceiling,
                windowDays,
                pinned,
                phone,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
