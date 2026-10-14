package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainOverrideCapacityRangeRule(
        int min,
        int max) implements BatchedApprovalChainOverrideRule {
    @Override
    public List<String> check(BatchedApprovalChainOverride item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
