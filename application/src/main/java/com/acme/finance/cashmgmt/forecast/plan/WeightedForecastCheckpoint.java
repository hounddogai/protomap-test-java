package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;

/** The record of a weighted forecast checkpoint and its current status. */
public final class WeightedForecastCheckpoint {
    private final String code;
    private String label;
    private String phone;
    private int attempts;
    private final String name;
    private double rate;
    private final int bookingDate;
    private final double fxRate;
    private final String country;
    private int endsAt;
    private WeightedForecastCheckpointStatus status;

    public WeightedForecastCheckpoint(
            String code,
            String label,
            String phone,
            int attempts,
            String name,
            double rate,
            int bookingDate,
            double fxRate,
            String country,
            int endsAt,
            WeightedForecastCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.attempts = attempts;
        this.name = name;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.fxRate = fxRate;
        this.country = country;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCountry() {
        return country;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public WeightedForecastCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedForecastCheckpointStatus status) {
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

    public boolean canMoveTo(WeightedForecastCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedForecastCheckpointStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WeightedForecastCheckpointStatus.FAILED;
            }
            case DONE -> {
                return next == WeightedForecastCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedForecastCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted forecast checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted forecast checkpoint", code);
    }

    public double netTotal() {
        return Math.round(((double) bookingDate - (double) endsAt) * 100.0) / 100.0;
    }

    public WeightedForecastCheckpoint copy() {
        return new WeightedForecastCheckpoint(
                code,
                label,
                phone,
                attempts,
                name,
                rate,
                bookingDate,
                fxRate,
                country,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
