package com.acme.finance.cashmgmt.sweep.slot;

public record RollingSweepForecastEndsAtOffsetAdjuster(double weight) implements RollingSweepForecastModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(RollingSweepForecast item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
