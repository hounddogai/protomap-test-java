package com.acme.finance.closeops.periodclose.closeestimate;

public record MinimumSeasonalPeriodCloseBatchAdjuster(double minimum) implements SeasonalPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalPeriodCloseBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
