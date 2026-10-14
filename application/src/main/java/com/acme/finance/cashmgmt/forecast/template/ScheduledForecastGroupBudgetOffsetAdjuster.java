package com.acme.finance.cashmgmt.forecast.template;

public record ScheduledForecastGroupBudgetOffsetAdjuster(double weight) implements ScheduledForecastGroupStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ScheduledForecastGroup item, double value) {
        return value + item.getBudget() * weight;
    }
}
