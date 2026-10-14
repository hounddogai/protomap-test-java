package com.acme.finance.closeops.consolidation.review;

public record PercentFallbackConsolidationRollupAdjuster(double percent) implements FallbackConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackConsolidationRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
