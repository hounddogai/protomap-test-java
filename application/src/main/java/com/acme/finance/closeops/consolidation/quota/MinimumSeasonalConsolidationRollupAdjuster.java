package com.acme.finance.closeops.consolidation.quota;

public record MinimumSeasonalConsolidationRollupAdjuster(double minimum) implements SeasonalConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalConsolidationRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
