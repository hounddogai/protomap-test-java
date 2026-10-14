package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBudgetRequiredTitleRule(String message) implements ApprovalChainBudgetRule {
    @Override
    public List<String> check(ApprovalChainBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
