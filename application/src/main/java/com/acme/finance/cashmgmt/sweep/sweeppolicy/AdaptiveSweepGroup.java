package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.text.Text;

/** A adaptive sweep group as the sweep team keeps it. */
public final class AdaptiveSweepGroup {
    private final String code;
    private final String label;
    private int startsAt;
    private final String externalRef;
    private final int windowDays;
    private final String fiscalPeriod;
    private final int bookingDate;
    private AdaptiveSweepGroupStatus status;

    public AdaptiveSweepGroup(
            String code,
            String label,
            int startsAt,
            String externalRef,
            int windowDays,
            String fiscalPeriod,
            int bookingDate,
            AdaptiveSweepGroupStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.externalRef = externalRef;
        this.windowDays = windowDays;
        this.fiscalPeriod = fiscalPeriod;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public AdaptiveSweepGroupStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSweepGroupStatus status) {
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

    public boolean canMoveTo(AdaptiveSweepGroupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == AdaptiveSweepGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSweepGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive sweep group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) windowDays * (double) bookingDate * 100.0) / 100.0;
    }

    public AdaptiveSweepGroup copy() {
        return new AdaptiveSweepGroup(
                code,
                label,
                startsAt,
                externalRef,
                windowDays,
                fiscalPeriod,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
