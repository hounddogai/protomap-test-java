package com.acme.finance.cashmgmt.forecast.draft;

public record ForecastDraftFloorValueOffsetAdjuster(double weight) implements ForecastDraftModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(ForecastDraft item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
