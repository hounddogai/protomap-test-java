package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundRequestAdjuster(double step) implements FundRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
