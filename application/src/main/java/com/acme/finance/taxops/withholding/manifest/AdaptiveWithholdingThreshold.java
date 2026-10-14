package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.text.Text;

/** One adaptive withholding threshold, with what the planners need to act on it. */
public final class AdaptiveWithholdingThreshold {
    private final String code;
    private final String title;
    private int startsAt;
    private final int tenorDays;
    private final String timezone;
    private final int bookingDate;
    private AdaptiveWithholdingThresholdStatus status;

    public AdaptiveWithholdingThreshold(
            String code,
            String title,
            int startsAt,
            int tenorDays,
            String timezone,
            int bookingDate,
            AdaptiveWithholdingThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public AdaptiveWithholdingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveWithholdingThresholdStatus status) {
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

    public boolean canMoveTo(AdaptiveWithholdingThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AdaptiveWithholdingThresholdStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == AdaptiveWithholdingThresholdStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveWithholdingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive withholding threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive withholding threshold", code);
    }

    public double netTotal() {
        return Math.round(((double) tenorDays + (double) bookingDate) * 100.0) / 100.0;
    }

    public AdaptiveWithholdingThreshold copy() {
        return new AdaptiveWithholdingThreshold(code, title, startsAt, tenorDays, timezone, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
