package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainSnapshotNameLengthRule(int maxLength) implements WeightedApprovalChainSnapshotRule {
    @Override
    public List<String> check(WeightedApprovalChainSnapshot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
