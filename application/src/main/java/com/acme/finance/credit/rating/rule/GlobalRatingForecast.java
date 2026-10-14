package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a global rating forecast and its current status. */
public final class GlobalRatingForecast {
    private final String code;
    private final String label;
    private String unit;
    private final double cost;
    private final Map<String, String> attributes;
    private final double fxRate;
    private String region;
    private final String description;
    private final double ratio;
    private final String source;
    private final int attempts;
    private GlobalRatingForecastStatus status;

    public GlobalRatingForecast(
            String code,
            String label,
            String unit,
            double cost,
            Map<String, String> attributes,
            double fxRate,
            String region,
            String description,
            double ratio,
            String source,
            int attempts,
            GlobalRatingForecastStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.cost = cost;
        this.attributes = attributes;
        this.fxRate = fxRate;
        this.region = region;
        this.description = description;
        this.ratio = ratio;
        this.source = source;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getCost() {
        return cost;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getDescription() {
        return description;
    }

    public double getRatio() {
        return ratio;
    }

    public String getSource() {
        return source;
    }

    public int getAttempts() {
        return attempts;
    }

    public GlobalRatingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalRatingForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalRatingForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == GlobalRatingForecastStatus.COMPLETED || next == GlobalRatingForecastStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == GlobalRatingForecastStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalRatingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global rating forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global rating forecast", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveVolume() {
        return Math.round((ratio - (double) attempts) * 100.0) / 100.0;
    }

    public GlobalRatingForecast copy() {
        return new GlobalRatingForecast(
                code,
                label,
                unit,
                cost,
                attributes,
                fxRate,
                region,
                description,
                ratio,
                source,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
