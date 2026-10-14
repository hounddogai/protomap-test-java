package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a nav cycle and its current status. */
public final class NavCycle {
    private final String code;
    private String name;
    private int batchSize;
    private final double rate;
    private String country;
    private final double weight;
    private final double exposure;
    private String unit;
    private NavCycleStatus status;

    public NavCycle(
            String code,
            String name,
            int batchSize,
            double rate,
            String country,
            double weight,
            double exposure,
            String unit,
            NavCycleStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.rate = rate;
        this.country = country;
        this.weight = weight;
        this.exposure = exposure;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getRate() {
        return rate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getWeight() {
        return weight;
    }

    public double getExposure() {
        return exposure;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public NavCycleStatus getStatus() {
        return status;
    }

    public void setStatus(NavCycleStatus status) {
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

    public boolean canMoveTo(NavCycleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == NavCycleStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(NavCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveLoad() {
        return Math.round(weight * exposure * 100.0) / 100.0;
    }

    public NavCycle copy() {
        return new NavCycle(code, name, batchSize, rate, country, weight, exposure, unit, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
