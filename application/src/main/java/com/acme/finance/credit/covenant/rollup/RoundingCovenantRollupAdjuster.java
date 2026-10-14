package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantRollupAdjuster(double step) implements CovenantRollupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
