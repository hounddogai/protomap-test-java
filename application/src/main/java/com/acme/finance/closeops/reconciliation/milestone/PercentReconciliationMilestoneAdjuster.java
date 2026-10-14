package com.acme.finance.closeops.reconciliation.milestone;

public record PercentReconciliationMilestoneAdjuster(double percent) implements ReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
