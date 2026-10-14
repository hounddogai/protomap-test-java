package com.acme.finance.closeops.reconciliation.threshold;

public record MinimumScheduledReconciliationCycleAdjuster(
        double minimum) implements ScheduledReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledReconciliationCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
