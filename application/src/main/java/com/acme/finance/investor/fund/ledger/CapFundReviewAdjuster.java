package com.acme.finance.investor.fund.ledger;

public record CapFundReviewAdjuster(double cap) implements FundReviewModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundReview item, double value) {
        return Math.min(value, cap);
    }
}
