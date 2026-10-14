package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainCheckpointRequiredGlAccountRule(String message) implements ApprovalChainCheckpointRule {
    @Override
    public List<String> check(ApprovalChainCheckpoint item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
