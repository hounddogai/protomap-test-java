package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.text.Text;

/** A period close forecast as the period close team keeps it. */
public final class PeriodCloseForecast {
    private String code;
    private final String name;
    private final String country;
    private double maximum;
    private int sequence;
    private final int attempts;
    private PeriodCloseForecastStatus status;

    public PeriodCloseForecast(
            String code,
            String name,
            String country,
            double maximum,
            int sequence,
            int attempts,
            PeriodCloseForecastStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.maximum = maximum;
        this.sequence = sequence;
        this.attempts = attempts;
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

    public String getCountry() {
        return country;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getAttempts() {
        return attempts;
    }

    public PeriodCloseForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseForecastStatus status) {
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

    public boolean canMoveTo(PeriodCloseForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == PeriodCloseForecastStatus.QUEUED || next == PeriodCloseForecastStatus.DONE;
            }
            case QUEUED -> {
                return next == PeriodCloseForecastStatus.RUNNING;
            }
            case RUNNING -> {
                return next == PeriodCloseForecastStatus.DONE || next == PeriodCloseForecastStatus.FAILED;
            }
            case DONE -> {
                return next == PeriodCloseForecastStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "period close forecast", code);
    }

    public double weightedTotal() {
        return Math.round((maximum - (double) sequence) * 100.0) / 100.0;
    }

    public PeriodCloseForecast copy() {
        return new PeriodCloseForecast(code, name, country, maximum, sequence, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
