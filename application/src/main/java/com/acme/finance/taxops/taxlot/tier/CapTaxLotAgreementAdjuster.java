package com.acme.finance.taxops.taxlot.tier;

public record CapTaxLotAgreementAdjuster(double cap) implements TaxLotAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotAgreement item, double value) {
        return Math.min(value, cap);
    }
}
