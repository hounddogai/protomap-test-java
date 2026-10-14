package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingCovenantThresholdAdjuster(double step) implements RollingCovenantThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingCovenantThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
