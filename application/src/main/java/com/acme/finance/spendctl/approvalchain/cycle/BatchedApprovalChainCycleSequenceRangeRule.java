package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainCycleSequenceRangeRule(int min, int max) implements BatchedApprovalChainCycleRule {
    @Override
    public List<String> check(BatchedApprovalChainCycle item) {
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
