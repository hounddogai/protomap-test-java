package com.acme.finance.closeops.consolidation.reservation;

public record PercentWeightedConsolidationEstimateAdjuster(
        double percent) implements WeightedConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedConsolidationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
