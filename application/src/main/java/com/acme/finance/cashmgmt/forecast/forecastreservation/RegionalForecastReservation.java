package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.kit.text.Text;

/** One regional forecast reservation, with what the planners need to act on it. */
public final class RegionalForecastReservation {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final double rate;
    private final int sequence;
    private final double fxRate;
    private final double maximum;
    private RegionalForecastReservationStatus status;

    public RegionalForecastReservation(
            String code,
            String name,
            int durationMinutes,
            double rate,
            int sequence,
            double fxRate,
            double maximum,
            RegionalForecastReservationStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.rate = rate;
        this.sequence = sequence;
        this.fxRate = fxRate;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getRate() {
        return rate;
    }

    public int getSequence() {
        return sequence;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMaximum() {
        return maximum;
    }

    public RegionalForecastReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalForecastReservationStatus status) {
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

    public boolean canMoveTo(RegionalForecastReservationStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalForecastReservationStatus.RESOLVED || next == RegionalForecastReservationStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RegionalForecastReservationStatus.RESOLVED || next == RegionalForecastReservationStatus.ARCHIVED;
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
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalForecastReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional forecast reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) durationMinutes + rate) * 100.0) / 100.0;
    }

    public RegionalForecastReservation copy() {
        return new RegionalForecastReservation(code, name, durationMinutes, rate, sequence, fxRate, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
