package com.acme.finance.closeops.consolidation.segment;

public record MinimumAdaptiveConsolidationEstimateAdjuster(
        double minimum) implements AdaptiveConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveConsolidationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
