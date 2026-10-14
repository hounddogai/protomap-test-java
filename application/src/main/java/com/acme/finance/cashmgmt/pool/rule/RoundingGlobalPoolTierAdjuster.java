package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalPoolTierAdjuster(double step) implements GlobalPoolTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalPoolTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
