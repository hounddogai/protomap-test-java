package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainReviewWeightRangeRule(
        double min,
        double max) implements TieredApprovalChainReviewRule {
    @Override
    public List<String> check(TieredApprovalChainReview item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
