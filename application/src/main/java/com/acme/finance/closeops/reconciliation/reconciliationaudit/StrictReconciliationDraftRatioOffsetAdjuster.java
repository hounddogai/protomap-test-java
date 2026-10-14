package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public record StrictReconciliationDraftRatioOffsetAdjuster(double weight) implements StrictReconciliationDraftAdjuster {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(StrictReconciliationDraft item, double value) {
        return value + item.getRatio() * weight;
    }
}
