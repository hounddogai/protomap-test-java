package com.acme.finance.taxops.taxreturn.returngroup;

public record RegionalTaxReturnProfileWeightOffsetAdjuster(double weight) implements RegionalTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(RegionalTaxReturnProfile item, double value) {
        return value + item.getWeight() * weight;
    }
}
