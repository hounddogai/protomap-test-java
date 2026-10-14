package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record PercentFallbackReconciliationDraftAdjuster(double percent) implements FallbackReconciliationDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackReconciliationDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
