package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedCapitalCallTierAdjuster(double step) implements WeightedCapitalCallTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedCapitalCallTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
