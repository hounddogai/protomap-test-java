package com.acme.finance.cashmgmt.forecast.slot;

public record PercentPendingForecastSlotAdjuster(double percent) implements PendingForecastSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingForecastSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
