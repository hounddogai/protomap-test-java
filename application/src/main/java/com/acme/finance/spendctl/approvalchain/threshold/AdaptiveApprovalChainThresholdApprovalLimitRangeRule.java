package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveApprovalChainThresholdApprovalLimitRangeRule(
        double min,
        double max) implements AdaptiveApprovalChainThresholdRule {
    @Override
    public List<String> check(AdaptiveApprovalChainThreshold item) {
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
