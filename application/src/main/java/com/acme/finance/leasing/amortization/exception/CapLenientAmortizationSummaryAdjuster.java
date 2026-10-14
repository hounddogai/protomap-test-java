package com.acme.finance.leasing.amortization.exception;

public record CapLenientAmortizationSummaryAdjuster(double cap) implements LenientAmortizationSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientAmortizationSummary item, double value) {
        return Math.min(value, cap);
    }
}
