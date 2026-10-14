package com.acme.finance.closeops.reconciliation.milestone;

public record MinimumReconciliationEntryAdjuster(double minimum) implements ReconciliationEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
