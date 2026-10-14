package com.acme.finance.taxops.taxreturn.snapshot;

public record CapTaxReturnProfileAdjuster(double cap) implements TaxReturnProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnProfile item, double value) {
        return Math.min(value, cap);
    }
}
