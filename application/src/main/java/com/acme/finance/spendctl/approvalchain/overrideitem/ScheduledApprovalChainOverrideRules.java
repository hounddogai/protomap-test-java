package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledApprovalChainOverrideRules {
    private ScheduledApprovalChainOverrideRules() {}

    public static ScheduledApprovalChainOverrideValidator defaultScheduledApprovalChainOverrideValidator() {
        return new ScheduledApprovalChainOverrideValidator(
                new ArrayList<>(List.of(
                        new ScheduledApprovalChainOverrideEndsAtRangeRule(120, 1000),
                        new ScheduledApprovalChainOverrideRequiredCodeRule("scheduled approval chain override needs this field"),
                        new ScheduledApprovalChainOverrideRequiredLabelRule(
                                "scheduled approval chain override needs this field"),
                        new ScheduledApprovalChainOverrideLabelLengthRule(32),
                        new ScheduledApprovalChainOverrideAllowedCodeRule(new ArrayList<>()))));
    }
}
