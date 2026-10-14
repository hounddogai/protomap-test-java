package com.acme.finance.taxops.taxreturn.window;

public record CapTaxReturnWindowAdjuster(double cap) implements TaxReturnWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnWindow item, double value) {
        return Math.min(value, cap);
    }
}
