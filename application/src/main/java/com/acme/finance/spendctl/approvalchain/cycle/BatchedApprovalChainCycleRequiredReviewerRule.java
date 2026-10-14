package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainCycleRequiredReviewerRule(String message) implements BatchedApprovalChainCycleRule {
    @Override
    public List<String> check(BatchedApprovalChainCycle item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
