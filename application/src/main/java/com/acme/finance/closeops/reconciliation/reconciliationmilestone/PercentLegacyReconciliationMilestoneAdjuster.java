package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record PercentLegacyReconciliationMilestoneAdjuster(
        double percent) implements LegacyReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyReconciliationMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
