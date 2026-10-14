package com.acme.finance.closeops.reconciliation.milestone;

public record CapReconciliationMilestoneAdjuster(double cap) implements ReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationMilestone item, double value) {
        return Math.min(value, cap);
    }
}
