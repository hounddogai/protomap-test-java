package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryApprovalChainAssignmentRequiredLabelRule(
        String message) implements PrimaryApprovalChainAssignmentRule {
    @Override
    public List<String> check(PrimaryApprovalChainAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
