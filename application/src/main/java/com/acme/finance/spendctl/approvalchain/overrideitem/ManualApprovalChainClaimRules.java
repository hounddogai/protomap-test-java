package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ManualApprovalChainClaimRules {
    private ManualApprovalChainClaimRules() {}

    public static ManualApprovalChainClaimValidator defaultManualApprovalChainClaimValidator() {
        return new ManualApprovalChainClaimValidator(
                new ArrayList<>(List.of(
                        new ManualApprovalChainClaimRequiredDescriptionRule("manual approval chain claim needs this field"),
                        new ManualApprovalChainClaimAllowedDescriptionRule(
                                new ArrayList<>(List.of("legacy", "fallback", "rolling"))),
                        new ManualApprovalChainClaimLocaleLengthRule(1000),
                        new ManualApprovalChainClaimRequiredNameRule("manual approval chain claim needs an entry"))));
    }
}
