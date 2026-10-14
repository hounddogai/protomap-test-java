package com.acme.finance.closeops.reconciliation.estimate;

public record ReconciliationWindowBudgetOffsetAdjuster(double weight) implements ReconciliationWindowModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ReconciliationWindow item, double value) {
        return value + item.getBudget() * weight;
    }
}
