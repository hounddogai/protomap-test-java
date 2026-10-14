package com.acme.finance.closeops.reconciliation.cycle;

public record MinimumLenientReconciliationSummaryAdjuster(
        double minimum) implements LenientReconciliationSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientReconciliationSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
