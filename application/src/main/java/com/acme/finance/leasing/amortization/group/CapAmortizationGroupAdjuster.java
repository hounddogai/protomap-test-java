package com.acme.finance.leasing.amortization.group;

public record CapAmortizationGroupAdjuster(double cap) implements AmortizationGroupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationGroup item, double value) {
        return Math.min(value, cap);
    }
}
