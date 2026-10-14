package com.acme.finance.fpna.driver.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultDriverTierAdjuster(double step) implements DefaultDriverTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultDriverTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
