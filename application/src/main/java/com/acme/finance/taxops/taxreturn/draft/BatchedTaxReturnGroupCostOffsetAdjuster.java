package com.acme.finance.taxops.taxreturn.draft;

public record BatchedTaxReturnGroupCostOffsetAdjuster(double weight) implements BatchedTaxReturnGroupModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(BatchedTaxReturnGroup item, double value) {
        return value + item.getCost() * weight;
    }
}
