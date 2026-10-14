package com.acme.finance.taxops.taxreturn.returngroup;

public record CapTaxReturnVarianceAdjuster(double cap) implements TaxReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnVariance item, double value) {
        return Math.min(value, cap);
    }
}
