package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryApprovalChainAssignmentRules {
    private PrimaryApprovalChainAssignmentRules() {}

    public static PrimaryApprovalChainAssignmentValidator defaultPrimaryApprovalChainAssignmentValidator() {
        return new PrimaryApprovalChainAssignmentValidator(
                new ArrayList<>(List.of(
                        new PrimaryApprovalChainAssignmentUnitLengthRule(3600),
                        new PrimaryApprovalChainAssignmentRequiredLabelRule(
                                "primary approval chain assignment needs this field"),
                        new PrimaryApprovalChainAssignmentRequiredCodeRule("primary approval chain assignment needs an entry"),
                        new PrimaryApprovalChainAssignmentCodePrefixRule("ACM"),
                        new PrimaryApprovalChainAssignmentCodeLengthRule(32))));
    }
}
