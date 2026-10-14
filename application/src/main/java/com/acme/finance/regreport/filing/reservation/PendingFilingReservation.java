package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.text.Text;

/** A pending filing reservation as the filing team keeps it. */
public final class PendingFilingReservation {
    private final String code;
    private final String name;
    private final int graceDays;
    private final double discount;
    private final double taxRate;
    private final String locale;
    private final int bookingDate;
    private PendingFilingReservationStatus status;

    public PendingFilingReservation(
            String code,
            String name,
            int graceDays,
            double discount,
            double taxRate,
            String locale,
            int bookingDate,
            PendingFilingReservationStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.discount = discount;
        this.taxRate = taxRate;
        this.locale = locale;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLocale() {
        return locale;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public PendingFilingReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PendingFilingReservationStatus status) {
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

    public boolean canMoveTo(PendingFilingReservationStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PendingFilingReservationStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PendingFilingReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending filing reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netVolume() {
        return Math.round((taxRate + (double) graceDays) * 100.0) / 100.0;
    }

    public PendingFilingReservation copy() {
        return new PendingFilingReservation(code, name, graceDays, discount, taxRate, locale, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
