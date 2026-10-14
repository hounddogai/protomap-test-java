package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantThresholdAdjuster(double step) implements CovenantThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
