package com.acme.finance.closeops.consolidation.review;

public record MinimumFallbackConsolidationRollupAdjuster(double minimum) implements FallbackConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackConsolidationRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
