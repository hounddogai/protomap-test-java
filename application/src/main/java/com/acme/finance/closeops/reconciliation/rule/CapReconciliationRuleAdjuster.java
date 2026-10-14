package com.acme.finance.closeops.reconciliation.rule;

public record CapReconciliationRuleAdjuster(double cap) implements ReconciliationRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationRule item, double value) {
        return Math.min(value, cap);
    }
}
