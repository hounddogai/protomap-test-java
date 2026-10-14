package com.acme.finance.closeops.reconciliation.plan;

public record MinimumReconciliationPlanAdjuster(double minimum) implements ReconciliationPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
