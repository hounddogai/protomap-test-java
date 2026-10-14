package com.acme.finance.cashmgmt.forecast.template;

public record ScheduledForecastDraftCapacityOffsetAdjuster(double weight) implements ScheduledForecastDraftStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ScheduledForecastDraft item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
