package com.acme.finance.closeops.reconciliation.threshold;

public record CapScheduledReconciliationCycleAdjuster(double cap) implements ScheduledReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledReconciliationCycle item, double value) {
        return Math.min(value, cap);
    }
}
