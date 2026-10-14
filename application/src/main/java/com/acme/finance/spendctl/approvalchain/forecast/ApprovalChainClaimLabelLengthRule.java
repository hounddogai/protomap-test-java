package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainClaimLabelLengthRule(int maxLength) implements ApprovalChainClaimRule {
    @Override
    public List<String> check(ApprovalChainClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
