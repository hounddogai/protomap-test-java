package com.acme.finance.closeops.consolidation.bundle;

public record PercentConsolidationRollupAdjuster(double percent) implements ConsolidationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ConsolidationRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
