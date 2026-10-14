package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record FallbackReconciliationDraftWindowDaysOffsetAdjuster(
        double weight) implements FallbackReconciliationDraftStep {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(FallbackReconciliationDraft item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
