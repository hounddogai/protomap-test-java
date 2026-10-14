package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record CapReconciliationSegmentAdjuster(double cap) implements ReconciliationSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationSegment item, double value) {
        return Math.min(value, cap);
    }
}
