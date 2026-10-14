package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;

/** The record of a distribution forecast and its current status. */
public final class DistributionForecast {
    private final String code;
    private final String name;
    private final String entityCode;
    private final double ceiling;
    private final int priority;
    private final boolean visible;
    private final double cost;
    private final double margin;
    private final String label;
    private final String country;
    private DistributionForecastStatus status;

    public DistributionForecast(
            String code,
            String name,
            String entityCode,
            double ceiling,
            int priority,
            boolean visible,
            double cost,
            double margin,
            String label,
            String country,
            DistributionForecastStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.ceiling = ceiling;
        this.priority = priority;
        this.visible = visible;
        this.cost = cost;
        this.margin = margin;
        this.label = label;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCost() {
        return cost;
    }

    public double getMargin() {
        return margin;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public DistributionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionForecastStatus status) {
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

    public boolean canMoveTo(DistributionForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == DistributionForecastStatus.FAILED;
            }
            case QUEUED -> {
                return next == DistributionForecastStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DistributionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double weightedValue() {
        return Math.round((margin + ceiling) * 100.0) / 100.0;
    }

    public DistributionForecast copy() {
        return new DistributionForecast(
                code,
                name,
                entityCode,
                ceiling,
                priority,
                visible,
                cost,
                margin,
                label,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
