package com.acme.finance.investor.fund.ledger;

import java.util.List;

public record TieredFundReviewAdjuster(List<Double> bounds, List<Double> rates) implements FundReviewModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FundReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
