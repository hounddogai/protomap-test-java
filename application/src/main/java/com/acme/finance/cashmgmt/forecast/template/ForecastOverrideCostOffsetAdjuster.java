package com.acme.finance.cashmgmt.forecast.template;

public record ForecastOverrideCostOffsetAdjuster(double weight) implements ForecastOverrideStep {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ForecastOverride item, double value) {
        return value + item.getCost() * weight;
    }
}
