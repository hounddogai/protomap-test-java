package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record ForecastMilestoneBudgetOffsetAdjuster(double weight) implements ForecastMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ForecastMilestone item, double value) {
        return value + item.getBudget() * weight;
    }
}
