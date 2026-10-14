package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

public record PercentGlobalConsolidationRollupAdjuster(double percent) implements GlobalConsolidationRollupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalConsolidationRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
