package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainClaimRequiredTimezoneRule(String message) implements WeightedApprovalChainClaimRule {
    @Override
    public List<String> check(WeightedApprovalChainClaim item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
