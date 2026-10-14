package com.acme.finance.closeops.reconciliation.rule;

public record MinimumReconciliationRuleAdjuster(double minimum) implements ReconciliationRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
