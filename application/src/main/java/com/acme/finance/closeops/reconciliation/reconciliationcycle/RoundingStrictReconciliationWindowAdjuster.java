package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictReconciliationWindowAdjuster(double step) implements StrictReconciliationWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictReconciliationWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
