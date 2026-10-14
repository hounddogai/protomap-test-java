package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalReconciliationCycleAdjuster(double step) implements GlobalReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalReconciliationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
