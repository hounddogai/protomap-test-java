package com.acme.finance.closeops.reconciliation.plan;

public record CapScheduledReconciliationRequestAdjuster(double cap) implements ScheduledReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledReconciliationRequest item, double value) {
        return Math.min(value, cap);
    }
}
