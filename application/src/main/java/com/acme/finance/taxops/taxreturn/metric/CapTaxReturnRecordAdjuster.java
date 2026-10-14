package com.acme.finance.taxops.taxreturn.metric;

public record CapTaxReturnRecordAdjuster(double cap) implements TaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnRecord item, double value) {
        return Math.min(value, cap);
    }
}
