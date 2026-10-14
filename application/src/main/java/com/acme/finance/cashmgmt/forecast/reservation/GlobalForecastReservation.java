package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.text.Text;

/** A global forecast reservation. Its code is unique within a tenant. */
public final class GlobalForecastReservation {
    private final String code;
    private final String name;
    private final int sequence;
    private final String glAccount;
    private final double weight;
    private final int limit;
    private final String description;
    private int startsAt;
    private final boolean pinned;
    private final double margin;
    private final double interestRate;
    private GlobalForecastReservationStatus status;

    public GlobalForecastReservation(
            String code,
            String name,
            int sequence,
            String glAccount,
            double weight,
            int limit,
            String description,
            int startsAt,
            boolean pinned,
            double margin,
            double interestRate,
            GlobalForecastReservationStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.glAccount = glAccount;
        this.weight = weight;
        this.limit = limit;
        this.description = description;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.margin = margin;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getWeight() {
        return weight;
    }

    public int getLimit() {
        return limit;
    }

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMargin() {
        return margin;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public GlobalForecastReservationStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalForecastReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalForecastReservationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == GlobalForecastReservationStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == GlobalForecastReservationStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == GlobalForecastReservationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalForecastReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global forecast reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global forecast reservation", code);
    }

    public double projectedTotal() {
        return Math.round((double) sequence * weight * 100.0) / 100.0;
    }

    public GlobalForecastReservation copy() {
        return new GlobalForecastReservation(
                code,
                name,
                sequence,
                glAccount,
                weight,
                limit,
                description,
                startsAt,
                pinned,
                margin,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
