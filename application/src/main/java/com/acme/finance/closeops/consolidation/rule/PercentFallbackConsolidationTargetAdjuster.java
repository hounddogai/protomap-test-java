package com.acme.finance.closeops.consolidation.rule;

public record PercentFallbackConsolidationTargetAdjuster(double percent) implements FallbackConsolidationTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackConsolidationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
