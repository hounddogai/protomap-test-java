package com.acme.finance.investor.capitalcall.request;

import java.util.Map;

public record CategoryBatchedCapitalCallReviewAdjuster(
        Map<String, Double> factors) implements BatchedCapitalCallReviewFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(BatchedCapitalCallReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
