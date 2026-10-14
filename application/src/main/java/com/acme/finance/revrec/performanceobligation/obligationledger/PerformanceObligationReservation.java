package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.text.Text;

/** One performance obligation reservation, with what the planners need to act on it. */
public final class PerformanceObligationReservation {
    private final String code;
    private final String name;
    private final boolean approved;
    private final double rate;
    private final String country;
    private PerformanceObligationReservationStatus status;

    public PerformanceObligationReservation(
            String code,
            String name,
            boolean approved,
            double rate,
            String country,
            PerformanceObligationReservationStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.rate = rate;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getRate() {
        return rate;
    }

    public String getCountry() {
        return country;
    }

    public PerformanceObligationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationReservationStatus status) {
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

    public boolean canMoveTo(PerformanceObligationReservationStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PerformanceObligationReservationStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PerformanceObligationReservationStatus.RESOLVED;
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
                return next == PerformanceObligationReservationStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return rate;
    }

    public PerformanceObligationReservation copy() {
        return new PerformanceObligationReservation(code, name, approved, rate, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
