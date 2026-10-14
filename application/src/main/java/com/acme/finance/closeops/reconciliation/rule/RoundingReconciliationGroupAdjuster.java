package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationGroupAdjuster(double step) implements ReconciliationGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
