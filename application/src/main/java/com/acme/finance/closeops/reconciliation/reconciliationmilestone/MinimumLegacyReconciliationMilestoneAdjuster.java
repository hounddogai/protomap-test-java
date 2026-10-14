package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record MinimumLegacyReconciliationMilestoneAdjuster(
        double minimum) implements LegacyReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyReconciliationMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
