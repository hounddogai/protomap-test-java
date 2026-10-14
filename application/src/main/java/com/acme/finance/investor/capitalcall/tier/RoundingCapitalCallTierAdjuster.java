package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallTierAdjuster(double step) implements CapitalCallTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
