package com.acme.finance.cashmgmt.forecast.agreement;

public record StrictForecastDraftMinimumOffsetAdjuster(double weight) implements StrictForecastDraftAdjuster {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(StrictForecastDraft item, double value) {
        return value + item.getMinimum() * weight;
    }
}
