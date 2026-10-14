package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainCheckpointBatchSizeRangeRule(
        int min,
        int max) implements CappedApprovalChainCheckpointRule {
    @Override
    public List<String> check(CappedApprovalChainCheckpoint item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
