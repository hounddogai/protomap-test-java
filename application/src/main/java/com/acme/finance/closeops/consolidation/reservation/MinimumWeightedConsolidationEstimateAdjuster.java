package com.acme.finance.closeops.consolidation.reservation;

public record MinimumWeightedConsolidationEstimateAdjuster(
        double minimum) implements WeightedConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedConsolidationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
