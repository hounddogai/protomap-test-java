package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveApprovalChainAssignmentEntityCodeLengthRule(
        int maxLength) implements AdaptiveApprovalChainAssignmentRule {
    @Override
    public List<String> check(AdaptiveApprovalChainAssignment item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
