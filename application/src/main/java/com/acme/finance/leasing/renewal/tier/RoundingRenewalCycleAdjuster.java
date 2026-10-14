package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalCycleAdjuster(double step) implements RenewalCycleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
