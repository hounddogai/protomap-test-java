package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal capital call reservation and its current status. */
public final class SeasonalCapitalCallReservation {
    private final String code;
    private final String name;
    private int startsAt;
    private final int limit;
    private double maximum;
    private final double weight;
    private final boolean visible;
    private final int updatedAt;
    private SeasonalCapitalCallReservationStatus status;

    public SeasonalCapitalCallReservation(
            String code,
            String name,
            int startsAt,
            int limit,
            double maximum,
            double weight,
            boolean visible,
            int updatedAt,
            SeasonalCapitalCallReservationStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.limit = limit;
        this.maximum = maximum;
        this.weight = weight;
        this.visible = visible;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public SeasonalCapitalCallReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCapitalCallReservationStatus status) {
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

    public boolean canMoveTo(SeasonalCapitalCallReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == SeasonalCapitalCallReservationStatus.REVOKED || next == SeasonalCapitalCallReservationStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCapitalCallReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal capital call reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) startsAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public SeasonalCapitalCallReservation copy() {
        return new SeasonalCapitalCallReservation(
                code,
                name,
                startsAt,
                limit,
                maximum,
                weight,
                visible,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
