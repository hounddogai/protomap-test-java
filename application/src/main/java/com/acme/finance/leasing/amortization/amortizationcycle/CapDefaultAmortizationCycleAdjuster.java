package com.acme.finance.leasing.amortization.amortizationcycle;

public record CapDefaultAmortizationCycleAdjuster(double cap) implements DefaultAmortizationCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultAmortizationCycle item, double value) {
        return Math.min(value, cap);
    }
}
