package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundTemplateAdjuster(double step) implements FundTemplateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
