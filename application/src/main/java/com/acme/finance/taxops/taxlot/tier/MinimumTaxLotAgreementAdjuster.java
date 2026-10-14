package com.acme.finance.taxops.taxlot.tier;

public record MinimumTaxLotAgreementAdjuster(double minimum) implements TaxLotAgreementFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
