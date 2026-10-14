package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTierRequiredCodeRule(String message) implements ApprovalChainTierRule {
    @Override
    public List<String> check(ApprovalChainTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
