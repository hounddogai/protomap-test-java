package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;

/** A nexus bundle. Its code is unique within a tenant. */
public final class NexusBundle {
    private final String code;
    private final String title;
    private final double rate;
    private final String unit;
    private final int bookingDate;
    private final String notes;
    private NexusBundleStatus status;

    public NexusBundle(
            String code,
            String title,
            double rate,
            String unit,
            int bookingDate,
            String notes,
            NexusBundleStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.unit = unit;
        this.bookingDate = bookingDate;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public String getUnit() {
        return unit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getNotes() {
        return notes;
    }

    public NexusBundleStatus getStatus() {
        return status;
    }

    public void setStatus(NexusBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusBundleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == NexusBundleStatus.RUNNING;
            }
            case RUNNING -> {
                return next == NexusBundleStatus.DONE;
            }
            case DONE -> {
                return next == NexusBundleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(NexusBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedTotal() {
        return Math.round((rate + (double) bookingDate) * 100.0) / 100.0;
    }

    public NexusBundle copy() {
        return new NexusBundle(code, title, rate, unit, bookingDate, notes, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
