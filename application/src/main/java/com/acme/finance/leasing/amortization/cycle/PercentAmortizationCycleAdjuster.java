package com.acme.finance.leasing.amortization.cycle;

public record PercentAmortizationCycleAdjuster(double percent) implements AmortizationCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
