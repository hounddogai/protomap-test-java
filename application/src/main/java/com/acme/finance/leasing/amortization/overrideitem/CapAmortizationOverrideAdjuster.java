package com.acme.finance.leasing.amortization.overrideitem;

public record CapAmortizationOverrideAdjuster(double cap) implements AmortizationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationOverride item, double value) {
        return Math.min(value, cap);
    }
}
