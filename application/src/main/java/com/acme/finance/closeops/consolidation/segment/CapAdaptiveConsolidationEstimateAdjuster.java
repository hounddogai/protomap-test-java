package com.acme.finance.closeops.consolidation.segment;

public record CapAdaptiveConsolidationEstimateAdjuster(double cap) implements AdaptiveConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveConsolidationEstimate item, double value) {
        return Math.min(value, cap);
    }
}
