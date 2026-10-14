package com.acme.finance.closeops.consolidation.bundle;

public record MinimumConsolidationRollupAdjuster(double minimum) implements ConsolidationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
