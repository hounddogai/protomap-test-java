package com.acme.finance.taxops.taxreturn.profile;

public record PercentPrimaryTaxReturnProfileAdjuster(double percent) implements PrimaryTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryTaxReturnProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
