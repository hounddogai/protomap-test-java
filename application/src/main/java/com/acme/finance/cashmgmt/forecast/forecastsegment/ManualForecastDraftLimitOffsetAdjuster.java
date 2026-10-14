package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record ManualForecastDraftLimitOffsetAdjuster(double weight) implements ManualForecastDraftFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(ManualForecastDraft item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
