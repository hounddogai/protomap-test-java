package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record PercentReconciliationSegmentAdjuster(double percent) implements ReconciliationSegmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
