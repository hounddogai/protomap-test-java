package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;

/** One standalone price policy, with what the planners need to act on it. */
public final class StandalonePricePolicy {
    private final String code;
    private String name;
    private int bookingDate;
    private String notes;
    private final int windowDays;
    private StandalonePricePolicyStatus status;

    public StandalonePricePolicy(
            String code,
            String name,
            int bookingDate,
            String notes,
            int windowDays,
            StandalonePricePolicyStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.notes = notes;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public StandalonePricePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePricePolicyStatus status) {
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

    public boolean canMoveTo(StandalonePricePolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StandalonePricePolicyStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == StandalonePricePolicyStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == StandalonePricePolicyStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePricePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "standalone price policy", code);
    }

    public double projectedTotal() {
        return Math.round(((double) bookingDate - (double) windowDays) * 100.0) / 100.0;
    }

    public StandalonePricePolicy copy() {
        return new StandalonePricePolicy(code, name, bookingDate, notes, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
