package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainReviewAmountRangeRule(
        double min,
        double max) implements TieredApprovalChainReviewRule {
    @Override
    public List<String> check(TieredApprovalChainReview item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
