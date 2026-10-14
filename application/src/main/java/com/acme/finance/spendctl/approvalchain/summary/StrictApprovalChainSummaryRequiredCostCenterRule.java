package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record StrictApprovalChainSummaryRequiredCostCenterRule(
        String message) implements StrictApprovalChainSummaryRule {
    @Override
    public List<String> check(StrictApprovalChainSummary item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
