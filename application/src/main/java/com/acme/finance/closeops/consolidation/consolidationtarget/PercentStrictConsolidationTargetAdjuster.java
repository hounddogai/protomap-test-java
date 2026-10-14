package com.acme.finance.closeops.consolidation.consolidationtarget;

public record PercentStrictConsolidationTargetAdjuster(double percent) implements StrictConsolidationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictConsolidationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
