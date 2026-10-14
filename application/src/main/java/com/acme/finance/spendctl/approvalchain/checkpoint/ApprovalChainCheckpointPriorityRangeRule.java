package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainCheckpointPriorityRangeRule(int min, int max) implements ApprovalChainCheckpointRule {
    @Override
    public List<String> check(ApprovalChainCheckpoint item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
