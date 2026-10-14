package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a tiered forecast metric and its current status. */
public final class TieredForecastMetric {
    private final String code;
    private final String name;
    private final String title;
    private final boolean visible;
    private final double score;
    private final double floorValue;
    private final String region;
    private final double fxRate;
    private final boolean pinned;
    private final int quantity;
    private final String source;
    private TieredForecastMetricStatus status;

    public TieredForecastMetric(
            String code,
            String name,
            String title,
            boolean visible,
            double score,
            double floorValue,
            String region,
            double fxRate,
            boolean pinned,
            int quantity,
            String source,
            TieredForecastMetricStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.visible = visible;
        this.score = score;
        this.floorValue = floorValue;
        this.region = region;
        this.fxRate = fxRate;
        this.pinned = pinned;
        this.quantity = quantity;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getRegion() {
        return region;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSource() {
        return source;
    }

    public TieredForecastMetricStatus getStatus() {
        return status;
    }

    public void setStatus(TieredForecastMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredForecastMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TieredForecastMetricStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredForecastMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered forecast metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) quantity - score) * 100.0) / 100.0;
    }

    public TieredForecastMetric copy() {
        return new TieredForecastMetric(
                code,
                name,
                title,
                visible,
                score,
                floorValue,
                region,
                fxRate,
                pinned,
                quantity,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
