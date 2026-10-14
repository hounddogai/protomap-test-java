package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.text.Text;

/** A nav entry. Its code is unique within a tenant. */
public final class NavEntry {
    private final String code;
    private final String title;
    private final String entityCode;
    private final double amount;
    private final int bookingDate;
    private NavEntryStatus status;

    public NavEntry(
            String code,
            String title,
            String entityCode,
            double amount,
            int bookingDate,
            NavEntryStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.amount = amount;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getAmount() {
        return amount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public NavEntryStatus getStatus() {
        return status;
    }

    public void setStatus(NavEntryStatus status) {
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

    public boolean canMoveTo(NavEntryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == NavEntryStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == NavEntryStatus.REOPENED;
            }
            case REOPENED -> {
                return next == NavEntryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(NavEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round((amount - (double) bookingDate) * 100.0) / 100.0;
    }

    public NavEntry copy() {
        return new NavEntry(code, title, entityCode, amount, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
