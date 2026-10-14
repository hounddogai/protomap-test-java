package com.acme.finance.closeops.consolidation.consolidationtarget;

public record MinimumConsolidationThresholdAdjuster(double minimum) implements ConsolidationThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
