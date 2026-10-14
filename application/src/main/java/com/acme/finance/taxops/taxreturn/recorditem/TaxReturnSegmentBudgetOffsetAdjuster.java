package com.acme.finance.taxops.taxreturn.recorditem;

public record TaxReturnSegmentBudgetOffsetAdjuster(double weight) implements TaxReturnSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(TaxReturnSegment item, double value) {
        return value + item.getBudget() * weight;
    }
}
