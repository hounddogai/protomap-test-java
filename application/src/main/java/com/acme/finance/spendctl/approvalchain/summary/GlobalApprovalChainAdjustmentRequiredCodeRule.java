package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainAdjustmentRequiredCodeRule(
        String message) implements GlobalApprovalChainAdjustmentRule {
    @Override
    public List<String> check(GlobalApprovalChainAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
