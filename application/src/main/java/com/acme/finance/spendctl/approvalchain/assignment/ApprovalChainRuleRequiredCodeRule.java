package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainRuleRequiredCodeRule(String message) implements ApprovalChainRuleRule {
    @Override
    public List<String> check(ApprovalChainRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
