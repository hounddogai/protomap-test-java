package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultFundMappingAdjuster(double step) implements DefaultFundMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultFundMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
