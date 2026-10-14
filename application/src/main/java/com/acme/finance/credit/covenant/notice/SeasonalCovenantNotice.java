package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.text.Text;

/** A seasonal covenant notice as the covenant team keeps it. */
public final class SeasonalCovenantNotice {
    private String code;
    private final String name;
    private int durationMinutes;
    private final double rate;
    private final int bookingDate;
    private SeasonalCovenantNoticeStatus status;

    public SeasonalCovenantNotice(
            String code,
            String name,
            int durationMinutes,
            double rate,
            int bookingDate,
            SeasonalCovenantNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public SeasonalCovenantNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCovenantNoticeStatus status) {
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

    public boolean canMoveTo(SeasonalCovenantNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SeasonalCovenantNoticeStatus.GRANTED || next == SeasonalCovenantNoticeStatus.EXPIRED;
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
                return next == SeasonalCovenantNoticeStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCovenantNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal covenant notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal covenant notice", code);
    }

    public double effectiveTotal() {
        return Math.round((double) bookingDate * (double) durationMinutes * 100.0) / 100.0;
    }

    public SeasonalCovenantNotice copy() {
        return new SeasonalCovenantNotice(code, name, durationMinutes, rate, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
