package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public record MinimumReconciliationScoreAdjuster(double minimum) implements ReconciliationScoreStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
