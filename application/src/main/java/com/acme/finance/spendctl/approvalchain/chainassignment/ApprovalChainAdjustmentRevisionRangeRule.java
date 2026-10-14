package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainAdjustmentRevisionRangeRule(int min, int max) implements ApprovalChainAdjustmentRule {
    @Override
    public List<String> check(ApprovalChainAdjustment item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
