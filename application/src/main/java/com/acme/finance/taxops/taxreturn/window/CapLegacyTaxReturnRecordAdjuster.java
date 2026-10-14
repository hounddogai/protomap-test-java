package com.acme.finance.taxops.taxreturn.window;

public record CapLegacyTaxReturnRecordAdjuster(double cap) implements LegacyTaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyTaxReturnRecord item, double value) {
        return Math.min(value, cap);
    }
}
