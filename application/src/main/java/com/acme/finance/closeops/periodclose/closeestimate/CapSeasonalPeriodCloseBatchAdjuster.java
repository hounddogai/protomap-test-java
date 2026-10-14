package com.acme.finance.closeops.periodclose.closeestimate;

public record CapSeasonalPeriodCloseBatchAdjuster(double cap) implements SeasonalPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalPeriodCloseBatch item, double value) {
        return Math.min(value, cap);
    }
}
