package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainAssignmentRequiredTitleRule(String message) implements ApprovalChainAssignmentRule {
    @Override
    public List<String> check(ApprovalChainAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
