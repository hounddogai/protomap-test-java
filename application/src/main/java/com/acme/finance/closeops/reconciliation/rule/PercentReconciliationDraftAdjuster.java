package com.acme.finance.closeops.reconciliation.rule;

public record PercentReconciliationDraftAdjuster(double percent) implements ReconciliationDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
