package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryApprovalChainAssignmentRequiredCodeRule(
        String message) implements PrimaryApprovalChainAssignmentRule {
    @Override
    public List<String> check(PrimaryApprovalChainAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
