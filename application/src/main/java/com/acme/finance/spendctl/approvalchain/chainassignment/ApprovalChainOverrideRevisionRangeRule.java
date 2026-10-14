package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainOverrideRevisionRangeRule(int min, int max) implements ApprovalChainOverrideRule {
    @Override
    public List<String> check(ApprovalChainOverride item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
