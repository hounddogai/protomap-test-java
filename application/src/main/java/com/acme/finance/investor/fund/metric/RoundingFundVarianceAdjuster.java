package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundVarianceAdjuster(double step) implements FundVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
