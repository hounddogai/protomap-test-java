package com.acme.finance.spendctl.approvalchain.profile;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainThresholdRequiredCodeRule(String message) implements ApprovalChainThresholdRule {
    @Override
    public List<String> check(ApprovalChainThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
