package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundTargetAdjuster(double step) implements FundTargetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
