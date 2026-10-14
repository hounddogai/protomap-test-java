package com.acme.finance.leasing.amortization.amortizationcycle;

public record CapAmortizationExceptionAdjuster(double cap) implements AmortizationExceptionFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationException item, double value) {
        return Math.min(value, cap);
    }
}
