package com.acme.finance.taxops.taxreturn.profile;

public record PercentDefaultTaxReturnAgreementAdjuster(double percent) implements DefaultTaxReturnAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultTaxReturnAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
