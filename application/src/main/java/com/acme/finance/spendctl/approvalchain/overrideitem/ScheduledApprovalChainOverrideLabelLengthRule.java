package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledApprovalChainOverrideLabelLengthRule(
        int maxLength) implements ScheduledApprovalChainOverrideRule {
    @Override
    public List<String> check(ScheduledApprovalChainOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
