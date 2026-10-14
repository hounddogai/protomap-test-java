package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainPlanPrincipalRangeRule(
        double min,
        double max) implements SeasonalApprovalChainPlanRule {
    @Override
    public List<String> check(SeasonalApprovalChainPlan item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
