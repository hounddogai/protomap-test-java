package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record MinimumReconciliationSegmentAdjuster(double minimum) implements ReconciliationSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
