package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainClaimSummaryLengthRule(int maxLength) implements ApprovalChainClaimRule {
    @Override
    public List<String> check(ApprovalChainClaim item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
