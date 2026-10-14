package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;

/** One scenario reservation, with what the planners need to act on it. */
public final class ScenarioReservation {
    private String code;
    private String title;
    private final String country;
    private double taxRate;
    private double ceiling;
    private final String source;
    private int updatedAt;
    private ScenarioReservationStatus status;

    public ScenarioReservation(
            String code,
            String title,
            String country,
            double taxRate,
            double ceiling,
            String source,
            int updatedAt,
            ScenarioReservationStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.taxRate = taxRate;
        this.ceiling = ceiling;
        this.source = source;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCountry() {
        return country;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getSource() {
        return source;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public ScenarioReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioReservationStatus status) {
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

    public boolean canMoveTo(ScenarioReservationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScenarioReservationStatus.WARMING || next == ScenarioReservationStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ScenarioReservationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scenario reservation", code);
    }

    public double weightedExposure() {
        return Math.round(taxRate * (double) updatedAt * 100.0) / 100.0;
    }

    public ScenarioReservation copy() {
        return new ScenarioReservation(code, title, country, taxRate, ceiling, source, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
