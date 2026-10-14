package com.acme.finance.closeops.reconciliation.budget;

public record MinimumReconciliationSummaryAdjuster(double minimum) implements ReconciliationSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
