package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.text.Text;

/** One variance reservation, with what the planners need to act on it. */
public final class VarianceReservation {
    private String code;
    private final String name;
    private int revision;
    private String country;
    private String currency;
    private VarianceReservationStatus status;

    public VarianceReservation(
            String code,
            String name,
            int revision,
            String country,
            String currency,
            VarianceReservationStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.country = country;
        this.currency = currency;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public VarianceReservationStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceReservationStatus status) {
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

    public boolean canMoveTo(VarianceReservationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == VarianceReservationStatus.VALIDATED || next == VarianceReservationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == VarianceReservationStatus.PUBLISHED || next == VarianceReservationStatus.RETIRED;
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

    public void moveTo(VarianceReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "variance reservation", code);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public VarianceReservation copy() {
        return new VarianceReservation(code, name, revision, country, currency, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
