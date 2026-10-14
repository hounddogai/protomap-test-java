package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryApprovalChainAssignmentCodeLengthRule(
        int maxLength) implements PrimaryApprovalChainAssignmentRule {
    @Override
    public List<String> check(PrimaryApprovalChainAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
