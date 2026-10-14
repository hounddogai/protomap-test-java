package com.acme.finance.cashmgmt.forecast.plan;

public record RegionalForecastMilestoneBatchSizeOffsetAdjuster(
        double weight) implements RegionalForecastMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(RegionalForecastMilestone item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
