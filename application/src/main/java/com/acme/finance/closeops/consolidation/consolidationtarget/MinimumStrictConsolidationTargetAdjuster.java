package com.acme.finance.closeops.consolidation.consolidationtarget;

public record MinimumStrictConsolidationTargetAdjuster(double minimum) implements StrictConsolidationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictConsolidationTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
