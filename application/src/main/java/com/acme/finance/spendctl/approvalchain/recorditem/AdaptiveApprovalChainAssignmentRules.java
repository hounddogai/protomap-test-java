package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveApprovalChainAssignmentRules {
    private AdaptiveApprovalChainAssignmentRules() {}

    public static AdaptiveApprovalChainAssignmentValidator defaultAdaptiveApprovalChainAssignmentValidator() {
        return new AdaptiveApprovalChainAssignmentValidator(
                new ArrayList<>(List.of(
                        new AdaptiveApprovalChainAssignmentRequiredChecksumRule(
                                "adaptive approval chain assignment needs an entry"),
                        new AdaptiveApprovalChainAssignmentEntityCodeLengthRule(86400),
                        new AdaptiveApprovalChainAssignmentRequiredEntityCodeRule(
                                "adaptive approval chain assignment needs an entry"))));
    }
}
