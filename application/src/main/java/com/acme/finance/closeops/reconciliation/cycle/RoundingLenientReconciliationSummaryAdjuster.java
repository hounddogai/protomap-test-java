package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientReconciliationSummaryAdjuster(double step) implements LenientReconciliationSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientReconciliationSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
