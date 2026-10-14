package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackReconciliationGroupAdjuster(double step) implements FallbackReconciliationGroupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackReconciliationGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
