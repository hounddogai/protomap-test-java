package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundBatchAdjuster(double step) implements FundBatchModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
