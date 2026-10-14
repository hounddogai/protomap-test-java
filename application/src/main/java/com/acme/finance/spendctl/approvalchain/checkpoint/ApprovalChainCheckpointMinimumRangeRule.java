package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainCheckpointMinimumRangeRule(double min, double max) implements ApprovalChainCheckpointRule {
    @Override
    public List<String> check(ApprovalChainCheckpoint item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
