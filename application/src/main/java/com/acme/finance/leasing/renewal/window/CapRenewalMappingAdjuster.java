package com.acme.finance.leasing.renewal.window;

public record CapRenewalMappingAdjuster(double cap) implements RenewalMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalMapping item, double value) {
        return Math.min(value, cap);
    }
}
