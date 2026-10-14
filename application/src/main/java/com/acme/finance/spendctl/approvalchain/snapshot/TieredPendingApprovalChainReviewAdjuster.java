package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.List;

public record TieredPendingApprovalChainReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingApprovalChainReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingApprovalChainReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
