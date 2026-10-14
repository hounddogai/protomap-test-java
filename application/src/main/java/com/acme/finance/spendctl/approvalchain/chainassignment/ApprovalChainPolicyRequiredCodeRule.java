package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainPolicyRequiredCodeRule(String message) implements ApprovalChainPolicyRule {
    @Override
    public List<String> check(ApprovalChainPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
