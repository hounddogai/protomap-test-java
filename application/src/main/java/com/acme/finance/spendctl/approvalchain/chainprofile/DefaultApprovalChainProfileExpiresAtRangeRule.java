package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record DefaultApprovalChainProfileExpiresAtRangeRule(
        int min,
        int max) implements DefaultApprovalChainProfileRule {
    @Override
    public List<String> check(DefaultApprovalChainProfile item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
