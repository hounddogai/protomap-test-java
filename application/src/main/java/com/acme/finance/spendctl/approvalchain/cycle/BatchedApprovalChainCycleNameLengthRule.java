package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainCycleNameLengthRule(int maxLength) implements BatchedApprovalChainCycleRule {
    @Override
    public List<String> check(BatchedApprovalChainCycle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
