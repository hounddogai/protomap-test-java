package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyFundBaselineAdjuster(double step) implements LegacyFundBaselineStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyFundBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
