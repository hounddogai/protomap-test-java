package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;

/** A seasonal liquidity metric. Its code is unique within a tenant. */
public final class SeasonalLiquidityMetric {
    private final String code;
    private final String name;
    private final String category;
    private final double principal;
    private final int tenorDays;
    private int updatedAt;
    private final double threshold;
    private final double weight;
    private SeasonalLiquidityMetricStatus status;

    public SeasonalLiquidityMetric(
            String code,
            String name,
            String category,
            double principal,
            int tenorDays,
            int updatedAt,
            double threshold,
            double weight,
            SeasonalLiquidityMetricStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.principal = principal;
        this.tenorDays = tenorDays;
        this.updatedAt = updatedAt;
        this.threshold = threshold;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getWeight() {
        return weight;
    }

    public SeasonalLiquidityMetricStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLiquidityMetricStatus status) {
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

    public boolean canMoveTo(SeasonalLiquidityMetricStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SeasonalLiquidityMetricStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == SeasonalLiquidityMetricStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalLiquidityMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal liquidity metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round((double) updatedAt * threshold * 100.0) / 100.0;
    }

    public SeasonalLiquidityMetric copy() {
        return new SeasonalLiquidityMetric(
                code,
                name,
                category,
                principal,
                tenorDays,
                updatedAt,
                threshold,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
