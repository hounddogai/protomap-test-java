package com.acme.finance.closeops.consolidation.segment;

public record PercentAdaptiveConsolidationEstimateAdjuster(
        double percent) implements AdaptiveConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveConsolidationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
