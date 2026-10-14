package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class WeightedApprovalChainClaimRules {
    private WeightedApprovalChainClaimRules() {}

    public static WeightedApprovalChainClaimValidator defaultWeightedApprovalChainClaimValidator() {
        return new WeightedApprovalChainClaimValidator(
                new ArrayList<>(List.of(
                        new WeightedApprovalChainClaimTitleLengthRule(80),
                        new WeightedApprovalChainClaimApprovedGuardRule(3600),
                        new WeightedApprovalChainClaimRequiredTitleRule("weighted approval chain claim needs a value"),
                        new WeightedApprovalChainClaimRequiredTimezoneRule("weighted approval chain claim needs a value"))));
    }
}
