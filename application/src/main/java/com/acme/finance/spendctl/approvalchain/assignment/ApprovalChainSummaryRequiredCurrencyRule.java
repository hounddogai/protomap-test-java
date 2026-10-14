package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainSummaryRequiredCurrencyRule(String message) implements ApprovalChainSummaryRule {
    @Override
    public List<String> check(ApprovalChainSummary item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
