package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryAmortizationCycleAdjuster(double step) implements PrimaryAmortizationCycleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryAmortizationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
