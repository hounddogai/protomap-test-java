package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictDriverTierAdjuster(double step) implements StrictDriverTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictDriverTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
