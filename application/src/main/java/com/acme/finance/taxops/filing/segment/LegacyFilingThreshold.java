package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;

/** The record of a legacy filing threshold and its current status. */
public final class LegacyFilingThreshold {
    private String code;
    private final String name;
    private int quantity;
    private double floorValue;
    private String country;
    private LegacyFilingThresholdStatus status;

    public LegacyFilingThreshold(
            String code,
            String name,
            int quantity,
            double floorValue,
            String country,
            LegacyFilingThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.floorValue = floorValue;
        this.country = country;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public LegacyFilingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyFilingThresholdStatus status) {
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

    public boolean canMoveTo(LegacyFilingThresholdStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacyFilingThresholdStatus.RUNNING;
            }
            case QUEUED -> {
                return next == LegacyFilingThresholdStatus.RUNNING || next == LegacyFilingThresholdStatus.FAILED;
            }
            case RUNNING -> {
                return next == LegacyFilingThresholdStatus.DONE || next == LegacyFilingThresholdStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyFilingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy filing threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) quantity + floorValue) * 100.0) / 100.0;
    }

    public LegacyFilingThreshold copy() {
        return new LegacyFilingThreshold(code, name, quantity, floorValue, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
