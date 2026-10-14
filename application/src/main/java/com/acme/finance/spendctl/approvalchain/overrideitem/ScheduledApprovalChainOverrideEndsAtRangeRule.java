package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledApprovalChainOverrideEndsAtRangeRule(
        int min,
        int max) implements ScheduledApprovalChainOverrideRule {
    @Override
    public List<String> check(ScheduledApprovalChainOverride item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
