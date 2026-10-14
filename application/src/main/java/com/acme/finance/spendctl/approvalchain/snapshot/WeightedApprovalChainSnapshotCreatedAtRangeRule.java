package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainSnapshotCreatedAtRangeRule(
        int min,
        int max) implements WeightedApprovalChainSnapshotRule {
    @Override
    public List<String> check(WeightedApprovalChainSnapshot item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
