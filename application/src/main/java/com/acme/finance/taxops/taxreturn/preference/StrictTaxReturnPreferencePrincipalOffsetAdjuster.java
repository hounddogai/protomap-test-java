package com.acme.finance.taxops.taxreturn.preference;

public record StrictTaxReturnPreferencePrincipalOffsetAdjuster(
        double weight) implements StrictTaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(StrictTaxReturnPreference item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
