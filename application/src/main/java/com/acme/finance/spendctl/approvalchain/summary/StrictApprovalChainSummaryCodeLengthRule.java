package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record StrictApprovalChainSummaryCodeLengthRule(int maxLength) implements StrictApprovalChainSummaryRule {
    @Override
    public List<String> check(StrictApprovalChainSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
