package com.acme.finance.cashmgmt.forecast.audit;

public record AdaptiveForecastAdjustmentUpdatedAtOffsetAdjuster(
        double weight) implements AdaptiveForecastAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(AdaptiveForecastAdjustment item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
