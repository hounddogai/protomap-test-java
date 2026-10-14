package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement override and its current status. */
public final class RemeasurementOverride {
    private final String code;
    private String title;
    private int tenorDays;
    private int endsAt;
    private double interestRate;
    private final int startsAt;
    private final int durationMinutes;
    private final double cost;
    private RemeasurementOverrideStatus status;

    public RemeasurementOverride(
            String code,
            String title,
            int tenorDays,
            int endsAt,
            double interestRate,
            int startsAt,
            int durationMinutes,
            double cost,
            RemeasurementOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.endsAt = endsAt;
        this.interestRate = interestRate;
        this.startsAt = startsAt;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public RemeasurementOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementOverrideStatus status) {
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

    public boolean canMoveTo(RemeasurementOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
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
                return next == RemeasurementOverrideStatus.REOPENED || next == RemeasurementOverrideStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RemeasurementOverrideStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "remeasurement override", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) endsAt + (double) startsAt) * 100.0) / 100.0;
    }

    public RemeasurementOverride copy() {
        return new RemeasurementOverride(
                code,
                title,
                tenorDays,
                endsAt,
                interestRate,
                startsAt,
                durationMinutes,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
