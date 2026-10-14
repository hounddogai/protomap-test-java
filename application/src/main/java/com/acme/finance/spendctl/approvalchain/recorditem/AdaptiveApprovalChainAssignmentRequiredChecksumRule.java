package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveApprovalChainAssignmentRequiredChecksumRule(
        String message) implements AdaptiveApprovalChainAssignmentRule {
    @Override
    public List<String> check(AdaptiveApprovalChainAssignment item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
