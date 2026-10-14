package com.acme.finance.closeops.consolidation.review;

public record CapFallbackConsolidationRollupAdjuster(double cap) implements FallbackConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackConsolidationRollup item, double value) {
        return Math.min(value, cap);
    }
}
