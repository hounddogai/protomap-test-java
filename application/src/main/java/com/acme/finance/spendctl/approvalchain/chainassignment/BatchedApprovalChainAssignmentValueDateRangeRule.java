package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainAssignmentValueDateRangeRule(
        int min,
        int max) implements BatchedApprovalChainAssignmentRule {
    @Override
    public List<String> check(BatchedApprovalChainAssignment item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
