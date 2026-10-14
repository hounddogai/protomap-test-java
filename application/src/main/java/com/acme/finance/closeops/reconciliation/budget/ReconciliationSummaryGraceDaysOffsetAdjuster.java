package com.acme.finance.closeops.reconciliation.budget;

public record ReconciliationSummaryGraceDaysOffsetAdjuster(double weight) implements ReconciliationSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ReconciliationSummary item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
