package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a lease record and its current status. */
public final class LeaseRecord {
    private final String code;
    private final String label;
    private final double minimum;
    private final boolean active;
    private final int quantity;
    private int startsAt;
    private final int bookingDate;
    private LeaseRecordStatus status;

    public LeaseRecord(
            String code,
            String label,
            double minimum,
            boolean active,
            int quantity,
            int startsAt,
            int bookingDate,
            LeaseRecordStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.active = active;
        this.quantity = quantity;
        this.startsAt = startsAt;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public LeaseRecordStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseRecordStatus status) {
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

    public boolean canMoveTo(LeaseRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LeaseRecordStatus.WITHDRAWN;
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

    public void moveTo(LeaseRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveTotal() {
        return Math.round(minimum * (double) startsAt * 100.0) / 100.0;
    }

    public LeaseRecord copy() {
        return new LeaseRecord(code, label, minimum, active, quantity, startsAt, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
