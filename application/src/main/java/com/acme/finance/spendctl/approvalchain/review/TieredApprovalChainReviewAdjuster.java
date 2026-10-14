package com.acme.finance.spendctl.approvalchain.review;

import java.util.List;

public record TieredApprovalChainReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ApprovalChainReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ApprovalChainReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
