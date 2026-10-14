package com.acme.finance.closeops.reconciliation.plan;

public record MinimumScheduledReconciliationRequestAdjuster(
        double minimum) implements ScheduledReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledReconciliationRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
