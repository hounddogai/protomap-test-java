package com.acme.finance.closeops.reconciliation.budget;

public record ReconciliationBudgetEndsAtOffsetAdjuster(double weight) implements ReconciliationBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(ReconciliationBudget item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
