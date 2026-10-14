package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDigestUpdatedAtRangeRule(int min, int max) implements ApprovalChainDigestRule {
    @Override
    public List<String> check(ApprovalChainDigest item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
