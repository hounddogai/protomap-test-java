package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundMappingAdjuster(double step) implements FundMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
