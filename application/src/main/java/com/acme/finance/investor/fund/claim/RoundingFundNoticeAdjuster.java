package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundNoticeAdjuster(double step) implements FundNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
