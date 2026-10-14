package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PendingPeriodCloseClaimRules {
    private PendingPeriodCloseClaimRules() {}

    public static PendingPeriodCloseClaimValidator defaultPendingPeriodCloseClaimValidator() {
        return new PendingPeriodCloseClaimValidator(
                new ArrayList<>(List.of(
                        new PendingPeriodCloseClaimRequiredCodeRule("pending period close claim needs this field"),
                        new PendingPeriodCloseClaimAllowedReviewerRule(new ArrayList<>(List.of("tiered"))),
                        new PendingPeriodCloseClaimRequiredTitleRule("pending period close claim needs this field"),
                        new PendingPeriodCloseClaimTitleLengthRule(80),
                        new PendingPeriodCloseClaimCodeLengthRule(3600))));
    }
}
