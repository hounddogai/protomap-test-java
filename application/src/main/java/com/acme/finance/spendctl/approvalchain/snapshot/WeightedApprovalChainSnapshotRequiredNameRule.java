package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainSnapshotRequiredNameRule(
        String message) implements WeightedApprovalChainSnapshotRule {
    @Override
    public List<String> check(WeightedApprovalChainSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
