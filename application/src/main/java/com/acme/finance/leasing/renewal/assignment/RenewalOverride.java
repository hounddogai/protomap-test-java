package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a renewal override and its current status. */
public final class RenewalOverride {
    private final String code;
    private String title;
    private int endsAt;
    private final int graceDays;
    private double budget;
    private final int bookingDate;
    private RenewalOverrideStatus status;

    public RenewalOverride(
            String code,
            String title,
            int endsAt,
            int graceDays,
            double budget,
            int bookingDate,
            RenewalOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.graceDays = graceDays;
        this.budget = budget;
        this.bookingDate = bookingDate;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public RenewalOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalOverrideStatus status) {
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

    public boolean canMoveTo(RenewalOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RenewalOverrideStatus.VALIDATED || next == RenewalOverrideStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == RenewalOverrideStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == RenewalOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RenewalOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) bookingDate - (double) graceDays) * 100.0) / 100.0;
    }

    public RenewalOverride copy() {
        return new RenewalOverride(code, title, endsAt, graceDays, budget, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
