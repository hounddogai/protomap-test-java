package com.acme.finance.taxops.taxreturn.profile;

public record MinimumPrimaryTaxReturnProfileAdjuster(double minimum) implements PrimaryTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryTaxReturnProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
