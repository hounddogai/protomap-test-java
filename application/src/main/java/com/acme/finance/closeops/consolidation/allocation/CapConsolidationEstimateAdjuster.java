package com.acme.finance.closeops.consolidation.allocation;

public record CapConsolidationEstimateAdjuster(double cap) implements ConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationEstimate item, double value) {
        return Math.min(value, cap);
    }
}
