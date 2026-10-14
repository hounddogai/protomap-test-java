package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundScoreAdjuster(double step) implements FundScoreStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
