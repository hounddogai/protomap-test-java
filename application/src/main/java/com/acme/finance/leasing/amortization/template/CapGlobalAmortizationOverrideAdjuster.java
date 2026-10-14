package com.acme.finance.leasing.amortization.template;

public record CapGlobalAmortizationOverrideAdjuster(double cap) implements GlobalAmortizationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalAmortizationOverride item, double value) {
        return Math.min(value, cap);
    }
}
