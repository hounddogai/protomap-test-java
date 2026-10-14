package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainCyclePriorityRangeRule(int min, int max) implements BatchedApprovalChainCycleRule {
    @Override
    public List<String> check(BatchedApprovalChainCycle item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
