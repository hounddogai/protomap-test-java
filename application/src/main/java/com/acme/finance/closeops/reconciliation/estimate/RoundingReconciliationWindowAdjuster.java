package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationWindowAdjuster(double step) implements ReconciliationWindowModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
