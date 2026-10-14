package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingForecastSlotAdjuster(double step) implements PendingForecastSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingForecastSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
