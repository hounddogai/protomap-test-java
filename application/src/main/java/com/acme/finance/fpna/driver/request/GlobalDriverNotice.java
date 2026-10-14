package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.text.Text;

/** A global driver notice as the driver team keeps it. */
public final class GlobalDriverNotice {
    private final String code;
    private final String label;
    private final String notes;
    private int bookingDate;
    private final double cost;
    private String phone;
    private final int retries;
    private final int sequence;
    private GlobalDriverNoticeStatus status;

    public GlobalDriverNotice(
            String code,
            String label,
            String notes,
            int bookingDate,
            double cost,
            String phone,
            int retries,
            int sequence,
            GlobalDriverNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.bookingDate = bookingDate;
        this.cost = cost;
        this.phone = phone;
        this.retries = retries;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getCost() {
        return cost;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getRetries() {
        return retries;
    }

    public int getSequence() {
        return sequence;
    }

    public GlobalDriverNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDriverNoticeStatus status) {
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

    public boolean canMoveTo(GlobalDriverNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalDriverNoticeStatus.GRANTED;
            }
            case GRANTED -> {
                return next == GlobalDriverNoticeStatus.REVOKED || next == GlobalDriverNoticeStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == GlobalDriverNoticeStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalDriverNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global driver notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global driver notice", code);
    }

    public double projectedExposure() {
        return Math.round(((double) bookingDate + (double) sequence) * 100.0) / 100.0;
    }

    public GlobalDriverNotice copy() {
        return new GlobalDriverNotice(code, label, notes, bookingDate, cost, phone, retries, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
