package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.text.Text;

/** One strict forecast draft, with what the planners need to act on it. */
public final class StrictForecastDraft {
    private String code;
    private final String name;
    private final int bookingDate;
    private final String ownerId;
    private String notes;
    private double minimum;
    private final double amount;
    private StrictForecastDraftStatus status;

    public StrictForecastDraft(
            String code,
            String name,
            int bookingDate,
            String ownerId,
            String notes,
            double minimum,
            double amount,
            StrictForecastDraftStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.ownerId = ownerId;
        this.notes = notes;
        this.minimum = minimum;
        this.amount = amount;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getAmount() {
        return amount;
    }

    public StrictForecastDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StrictForecastDraftStatus status) {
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

    public boolean canMoveTo(StrictForecastDraftStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictForecastDraftStatus.READY || next == StrictForecastDraftStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictForecastDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict forecast draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round((minimum - amount) * 100.0) / 100.0;
    }

    public StrictForecastDraft copy() {
        return new StrictForecastDraft(code, name, bookingDate, ownerId, notes, minimum, amount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
