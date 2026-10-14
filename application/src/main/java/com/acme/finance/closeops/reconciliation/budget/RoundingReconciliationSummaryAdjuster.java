package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationSummaryAdjuster(double step) implements ReconciliationSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
