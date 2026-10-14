package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictReconciliationDraftAdjuster(double step) implements StrictReconciliationDraftAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictReconciliationDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
