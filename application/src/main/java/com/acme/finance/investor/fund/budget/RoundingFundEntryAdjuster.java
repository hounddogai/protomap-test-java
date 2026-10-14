package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundEntryAdjuster(double step) implements FundEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
