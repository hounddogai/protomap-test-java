package com.acme.finance.closeops.consolidation.allocation;

public record MinimumConsolidationEstimateAdjuster(double minimum) implements ConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
