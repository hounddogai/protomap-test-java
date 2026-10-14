package com.acme.finance.closeops.consolidation.reservation;

public record CapWeightedConsolidationEstimateAdjuster(double cap) implements WeightedConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedConsolidationEstimate item, double value) {
        return Math.min(value, cap);
    }
}
