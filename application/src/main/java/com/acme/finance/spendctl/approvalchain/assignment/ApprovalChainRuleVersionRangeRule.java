package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRuleVersionRangeRule(int min, int max) implements ApprovalChainRuleRule {
    @Override
    public List<String> check(ApprovalChainRule item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
