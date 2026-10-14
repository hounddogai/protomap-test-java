package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryApprovalChainAssignmentUnitLengthRule(
        int maxLength) implements PrimaryApprovalChainAssignmentRule {
    @Override
    public List<String> check(PrimaryApprovalChainAssignment item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
