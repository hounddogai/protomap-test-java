package com.acme.finance.closeops.reconciliation.threshold;

public record ScheduledReconciliationCycleWeightOffsetAdjuster(
        double weight) implements ScheduledReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(ScheduledReconciliationCycle item, double value) {
        return value + item.getWeight() * weight;
    }
}
