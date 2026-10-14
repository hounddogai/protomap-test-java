package com.acme.finance.spendctl.approvalchain.review;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainSegmentActiveGuardRule(double limit) implements ApprovalChainSegmentRule {
    @Override
    public List<String> check(ApprovalChainSegment item) {
        if (item.isActive() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while active", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
