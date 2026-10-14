package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledFundVarianceAdjuster(double step) implements ScheduledFundVarianceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledFundVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
