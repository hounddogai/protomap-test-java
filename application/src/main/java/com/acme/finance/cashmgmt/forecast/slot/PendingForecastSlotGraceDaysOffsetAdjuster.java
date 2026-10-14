package com.acme.finance.cashmgmt.forecast.slot;

public record PendingForecastSlotGraceDaysOffsetAdjuster(double weight) implements PendingForecastSlotFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(PendingForecastSlot item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
