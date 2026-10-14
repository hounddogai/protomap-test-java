package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundRecordAdjuster(double step) implements FundRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
