package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTargetRequiredTimezoneRule(String message) implements ApprovalChainTargetRule {
    @Override
    public List<String> check(ApprovalChainTarget item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
