package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainPlanVisibleGuardRule(int limit) implements SeasonalApprovalChainPlanRule {
    @Override
    public List<String> check(SeasonalApprovalChainPlan item) {
        if (item.isVisible() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while visible", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
