package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundDraftAdjuster(double step) implements FundDraftModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
