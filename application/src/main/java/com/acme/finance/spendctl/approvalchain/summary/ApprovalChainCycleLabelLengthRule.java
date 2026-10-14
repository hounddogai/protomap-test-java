package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainCycleLabelLengthRule(int maxLength) implements ApprovalChainCycleRule {
    @Override
    public List<String> check(ApprovalChainCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
