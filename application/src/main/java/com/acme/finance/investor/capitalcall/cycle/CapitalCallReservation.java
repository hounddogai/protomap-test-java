package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.text.Text;

/** A capital call reservation as the capital call team keeps it. */
public final class CapitalCallReservation {
    private final String code;
    private final String title;
    private int updatedAt;
    private final int bookingDate;
    private final boolean archived;
    private final String costCenter;
    private CapitalCallReservationStatus status;

    public CapitalCallReservation(
            String code,
            String title,
            int updatedAt,
            int bookingDate,
            boolean archived,
            String costCenter,
            CapitalCallReservationStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public CapitalCallReservationStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == CapitalCallReservationStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) updatedAt + (double) bookingDate) * 100.0) / 100.0;
    }

    public CapitalCallReservation copy() {
        return new CapitalCallReservation(code, title, updatedAt, bookingDate, archived, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
