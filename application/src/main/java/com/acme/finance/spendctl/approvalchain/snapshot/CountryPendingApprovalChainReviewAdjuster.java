package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.Map;

public record CountryPendingApprovalChainReviewAdjuster(
        Map<String, Double> factors) implements PendingApprovalChainReviewAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PendingApprovalChainReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
