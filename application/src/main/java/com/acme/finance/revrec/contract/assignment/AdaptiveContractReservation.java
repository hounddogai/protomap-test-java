package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.text.Text;

/** A adaptive contract reservation. Its code is unique within a tenant. */
public final class AdaptiveContractReservation {
    private String code;
    private String label;
    private String country;
    private final double amount;
    private int tenorDays;
    private final int bookingDate;
    private AdaptiveContractReservationStatus status;

    public AdaptiveContractReservation(
            String code,
            String label,
            String country,
            double amount,
            int tenorDays,
            int bookingDate,
            AdaptiveContractReservationStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.amount = amount;
        this.tenorDays = tenorDays;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getAmount() {
        return amount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public AdaptiveContractReservationStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveContractReservationStatus status) {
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

    public boolean canMoveTo(AdaptiveContractReservationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveContractReservationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveContractReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive contract reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive contract reservation", code);
    }

    public double projectedTotal() {
        return Math.round(((double) bookingDate - (double) tenorDays) * 100.0) / 100.0;
    }

    public AdaptiveContractReservation copy() {
        return new AdaptiveContractReservation(code, label, country, amount, tenorDays, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
