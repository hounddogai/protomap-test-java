package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainClaimRequiredLabelRule(String message) implements ApprovalChainClaimRule {
    @Override
    public List<String> check(ApprovalChainClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
