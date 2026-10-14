package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentClaimRules {
    private CommitmentClaimRules() {}

    public static CommitmentClaimValidator defaultCommitmentClaimValidator() {
        return new CommitmentClaimValidator(
                new ArrayList<>(List.of(
                        new CommitmentClaimAllowedCodeRule(new ArrayList<>(List.of("global"))),
                        new CommitmentClaimBookingDateRangeRule(64, 255),
                        new CommitmentClaimCeilingRangeRule(2.0, 542.8),
                        new CommitmentClaimPrincipalRangeRule(3.9, 508.5),
                        new CommitmentClaimRequiredCodeRule("commitment claim needs this field"),
                        new CommitmentClaimCodePrefixRule("OPS"))));
    }
}
