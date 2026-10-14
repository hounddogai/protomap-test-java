package com.acme.finance.cashmgmt.sweep.forecast;

public record SweepForecastCostOffsetAdjuster(double weight) implements SweepForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(SweepForecast item, double value) {
        return value + item.getCost() * weight;
    }
}
