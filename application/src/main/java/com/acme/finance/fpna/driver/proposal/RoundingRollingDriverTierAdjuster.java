package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingDriverTierAdjuster(double step) implements RollingDriverTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingDriverTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
