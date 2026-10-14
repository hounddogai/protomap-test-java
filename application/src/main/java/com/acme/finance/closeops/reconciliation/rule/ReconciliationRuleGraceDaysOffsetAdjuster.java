package com.acme.finance.closeops.reconciliation.rule;

public record ReconciliationRuleGraceDaysOffsetAdjuster(double weight) implements ReconciliationRuleFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ReconciliationRule item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
