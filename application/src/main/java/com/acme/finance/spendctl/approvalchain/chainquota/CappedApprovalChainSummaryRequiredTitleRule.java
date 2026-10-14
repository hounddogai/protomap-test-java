package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainSummaryRequiredTitleRule(String message) implements CappedApprovalChainSummaryRule {
    @Override
    public List<String> check(CappedApprovalChainSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
