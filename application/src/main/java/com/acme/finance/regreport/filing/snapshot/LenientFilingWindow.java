package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.text.Text;

/** One lenient filing window, with what the planners need to act on it. */
public final class LenientFilingWindow {
    private final String code;
    private final String title;
    private final String segment;
    private String notes;
    private final int windowDays;
    private final int bookingDate;
    private int durationMinutes;
    private final String checksum;
    private final double cost;
    private final int quantity;
    private final String fiscalPeriod;
    private LenientFilingWindowStatus status;

    public LenientFilingWindow(
            String code,
            String title,
            String segment,
            String notes,
            int windowDays,
            int bookingDate,
            int durationMinutes,
            String checksum,
            double cost,
            int quantity,
            String fiscalPeriod,
            LenientFilingWindowStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.notes = notes;
        this.windowDays = windowDays;
        this.bookingDate = bookingDate;
        this.durationMinutes = durationMinutes;
        this.checksum = checksum;
        this.cost = cost;
        this.quantity = quantity;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCost() {
        return cost;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public LenientFilingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LenientFilingWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientFilingWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LenientFilingWindowStatus.REJECTED || next == LenientFilingWindowStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientFilingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient filing window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(((double) bookingDate - (double) windowDays) * 100.0) / 100.0;
    }

    public LenientFilingWindow copy() {
        return new LenientFilingWindow(
                code,
                title,
                segment,
                notes,
                windowDays,
                bookingDate,
                durationMinutes,
                checksum,
                cost,
                quantity,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
