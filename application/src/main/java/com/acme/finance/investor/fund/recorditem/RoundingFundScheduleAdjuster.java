package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundScheduleAdjuster(double step) implements FundScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
