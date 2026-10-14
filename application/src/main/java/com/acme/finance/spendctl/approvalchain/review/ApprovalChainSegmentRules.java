package com.acme.finance.spendctl.approvalchain.review;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainSegmentRules {
    private ApprovalChainSegmentRules() {}

    public static ApprovalChainSegmentValidator defaultApprovalChainSegmentValidator() {
        return new ApprovalChainSegmentValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainSegmentActiveGuardRule(3.6),
                        new ApprovalChainSegmentChecksumLengthRule(32),
                        new ApprovalChainSegmentRequiredCodeRule("approval chain segment needs a value"),
                        new ApprovalChainSegmentRequiredChecksumRule("approval chain segment needs a value"),
                        new ApprovalChainSegmentAllowedChecksumRule(new ArrayList<>(List.of("tiered", "scheduled", "seasonal"))),
                        new ApprovalChainSegmentLabelLengthRule(1000))));
    }
}
