package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainOverrideRequiredCodeRule(String message) implements BatchedApprovalChainOverrideRule {
    @Override
    public List<String> check(BatchedApprovalChainOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
