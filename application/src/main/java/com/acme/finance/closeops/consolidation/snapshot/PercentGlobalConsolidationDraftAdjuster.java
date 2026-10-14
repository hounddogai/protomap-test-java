package com.acme.finance.closeops.consolidation.snapshot;

public record PercentGlobalConsolidationDraftAdjuster(double percent) implements GlobalConsolidationDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalConsolidationDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
