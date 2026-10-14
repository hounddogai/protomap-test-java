package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultAmortizationCycleAdjuster(double step) implements DefaultAmortizationCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultAmortizationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
