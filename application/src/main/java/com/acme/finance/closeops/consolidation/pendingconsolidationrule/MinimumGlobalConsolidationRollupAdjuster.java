package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

public record MinimumGlobalConsolidationRollupAdjuster(double minimum) implements GlobalConsolidationRollupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalConsolidationRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
