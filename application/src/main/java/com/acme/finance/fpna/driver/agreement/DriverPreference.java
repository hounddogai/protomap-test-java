package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a driver preference and its current status. */
public final class DriverPreference {
    private String code;
    private String label;
    private final int graceDays;
    private final String country;
    private final double discount;
    private final double floorValue;
    private final double fxRate;
    private final int priority;
    private final double taxRate;
    private int startsAt;
    private final int windowDays;
    private DriverPreferenceStatus status;

    public DriverPreference(
            String code,
            String label,
            int graceDays,
            String country,
            double discount,
            double floorValue,
            double fxRate,
            int priority,
            double taxRate,
            int startsAt,
            int windowDays,
            DriverPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.country = country;
        this.discount = discount;
        this.floorValue = floorValue;
        this.fxRate = fxRate;
        this.priority = priority;
        this.taxRate = taxRate;
        this.startsAt = startsAt;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCountry() {
        return country;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getPriority() {
        return priority;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public DriverPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DriverPreferenceStatus status) {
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

    public boolean canMoveTo(DriverPreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DriverPreferenceStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == DriverPreferenceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DriverPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "driver preference", code);
    }

    public double adjustedExposure() {
        return Math.round(fxRate * (double) windowDays * 100.0) / 100.0;
    }

    public DriverPreference copy() {
        return new DriverPreference(
                code,
                label,
                graceDays,
                country,
                discount,
                floorValue,
                fxRate,
                priority,
                taxRate,
                startsAt,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
