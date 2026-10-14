package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTemplateRequiredSummaryRule(String message) implements ApprovalChainTemplateRule {
    @Override
    public List<String> check(ApprovalChainTemplate item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
