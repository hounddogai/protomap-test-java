package com.acme.finance.taxops.taxreturn.review;

public record TaxReturnMappingWeightOffsetAdjuster(double weight) implements TaxReturnMappingAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(TaxReturnMapping item, double value) {
        return value + item.getWeight() * weight;
    }
}
