package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBatchBatchSizeRangeRule(int min, int max) implements ApprovalChainBatchRule {
    @Override
    public List<String> check(ApprovalChainBatch item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
