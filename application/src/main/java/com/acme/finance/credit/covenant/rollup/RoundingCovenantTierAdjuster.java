package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantTierAdjuster(double step) implements CovenantTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
