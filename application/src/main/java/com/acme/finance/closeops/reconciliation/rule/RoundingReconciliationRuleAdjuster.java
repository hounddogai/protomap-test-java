package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationRuleAdjuster(double step) implements ReconciliationRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
