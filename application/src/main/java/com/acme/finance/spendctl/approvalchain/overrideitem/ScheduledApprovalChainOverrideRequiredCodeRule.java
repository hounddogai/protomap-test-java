package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledApprovalChainOverrideRequiredCodeRule(
        String message) implements ScheduledApprovalChainOverrideRule {
    @Override
    public List<String> check(ScheduledApprovalChainOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
