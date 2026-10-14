package com.acme.finance.leasing.amortization.template;

public record CapAmortizationProfileAdjuster(double cap) implements AmortizationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationProfile item, double value) {
        return Math.min(value, cap);
    }
}
