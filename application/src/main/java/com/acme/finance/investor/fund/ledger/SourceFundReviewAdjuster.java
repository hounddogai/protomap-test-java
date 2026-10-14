package com.acme.finance.investor.fund.ledger;

import java.util.Map;

public record SourceFundReviewAdjuster(Map<String, Double> factors) implements FundReviewModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(FundReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
