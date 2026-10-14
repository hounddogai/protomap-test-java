package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;

/** A rating reservation as the rating team keeps it. */
public final class RatingReservation {
    private final String code;
    private final String title;
    private final String country;
    private final String description;
    private final double taxRate;
    private final double weight;
    private final String externalRef;
    private RatingReservationStatus status;

    public RatingReservation(
            String code,
            String title,
            String country,
            String description,
            double taxRate,
            double weight,
            String externalRef,
            RatingReservationStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.description = description;
        this.taxRate = taxRate;
        this.weight = weight;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public String getDescription() {
        return description;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public RatingReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RatingReservationStatus status) {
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

    public boolean canMoveTo(RatingReservationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RatingReservationStatus.WARMING || next == RatingReservationStatus.STOPPED;
            }
            case WARMING -> {
                return next == RatingReservationStatus.READY;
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

    public void moveTo(RatingReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveExposure() {
        return Math.round((taxRate - weight) * 100.0) / 100.0;
    }

    public RatingReservation copy() {
        return new RatingReservation(code, title, country, description, taxRate, weight, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
