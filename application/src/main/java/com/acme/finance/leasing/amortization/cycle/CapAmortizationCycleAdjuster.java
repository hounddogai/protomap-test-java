package com.acme.finance.leasing.amortization.cycle;

public record CapAmortizationCycleAdjuster(double cap) implements AmortizationCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationCycle item, double value) {
        return Math.min(value, cap);
    }
}
