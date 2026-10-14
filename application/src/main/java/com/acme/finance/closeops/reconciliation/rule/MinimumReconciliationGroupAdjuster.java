package com.acme.finance.closeops.reconciliation.rule;

public record MinimumReconciliationGroupAdjuster(double minimum) implements ReconciliationGroupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
