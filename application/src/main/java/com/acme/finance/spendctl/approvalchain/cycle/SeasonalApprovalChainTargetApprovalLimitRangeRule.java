package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainTargetApprovalLimitRangeRule(
        double min,
        double max) implements SeasonalApprovalChainTargetRule {
    @Override
    public List<String> check(SeasonalApprovalChainTarget item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
