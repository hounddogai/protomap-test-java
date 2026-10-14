package com.acme.finance.closeops.reconciliation.rollup;

public record MinimumReconciliationVarianceAdjuster(double minimum) implements ReconciliationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
