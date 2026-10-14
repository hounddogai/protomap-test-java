package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundReviewAdjuster(double step) implements FundReviewModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
