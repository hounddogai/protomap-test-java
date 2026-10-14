package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledApprovalChainOverrideRequiredLabelRule(
        String message) implements ScheduledApprovalChainOverrideRule {
    @Override
    public List<String> check(ScheduledApprovalChainOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
