package com.acme.finance.taxops.taxreturn.returngroup;

public record MinimumRegionalTaxReturnProfileAdjuster(double minimum) implements RegionalTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalTaxReturnProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
