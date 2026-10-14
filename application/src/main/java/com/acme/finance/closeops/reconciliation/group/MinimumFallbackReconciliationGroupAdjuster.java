package com.acme.finance.closeops.reconciliation.group;

public record MinimumFallbackReconciliationGroupAdjuster(double minimum) implements FallbackReconciliationGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackReconciliationGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
