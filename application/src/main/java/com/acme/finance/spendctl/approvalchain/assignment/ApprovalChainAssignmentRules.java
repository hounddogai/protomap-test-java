package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainAssignmentRules {
    private ApprovalChainAssignmentRules() {}

    public static ApprovalChainAssignmentValidator defaultApprovalChainAssignmentValidator() {
        return new ApprovalChainAssignmentValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainAssignmentRequiredReviewerRule("approval chain assignment needs an entry"),
                        new ApprovalChainAssignmentRequiredTitleRule("approval chain assignment needs an entry"),
                        new ApprovalChainAssignmentReviewerLengthRule(120))));
    }
}
