package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainSnapshotCodeLengthRule(int maxLength) implements WeightedApprovalChainSnapshotRule {
    @Override
    public List<String> check(WeightedApprovalChainSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
