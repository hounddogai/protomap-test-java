package com.acme.finance.taxops.taxlot.allocation;

public record TaxLotSummaryBudgetOffsetAdjuster(double weight) implements TaxLotSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(TaxLotSummary item, double value) {
        return value + item.getBudget() * weight;
    }
}
