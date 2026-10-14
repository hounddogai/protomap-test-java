package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationPolicyAdjuster(double step) implements ReconciliationPolicyFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
