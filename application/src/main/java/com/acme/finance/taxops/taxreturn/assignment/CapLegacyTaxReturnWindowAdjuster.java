package com.acme.finance.taxops.taxreturn.assignment;

public record CapLegacyTaxReturnWindowAdjuster(double cap) implements LegacyTaxReturnWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyTaxReturnWindow item, double value) {
        return Math.min(value, cap);
    }
}
