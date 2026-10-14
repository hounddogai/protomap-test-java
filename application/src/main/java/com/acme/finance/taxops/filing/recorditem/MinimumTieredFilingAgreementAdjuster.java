package com.acme.finance.taxops.filing.recorditem;

public record MinimumTieredFilingAgreementAdjuster(double minimum) implements TieredFilingAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredFilingAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
