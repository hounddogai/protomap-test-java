package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainPlanRequiredReviewerRule(String message) implements ApprovalChainPlanRule {
    @Override
    public List<String> check(ApprovalChainPlan item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
