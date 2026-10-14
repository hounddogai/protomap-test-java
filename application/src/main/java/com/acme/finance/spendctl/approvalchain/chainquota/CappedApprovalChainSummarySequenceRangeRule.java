package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainSummarySequenceRangeRule(int min, int max) implements CappedApprovalChainSummaryRule {
    @Override
    public List<String> check(CappedApprovalChainSummary item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
