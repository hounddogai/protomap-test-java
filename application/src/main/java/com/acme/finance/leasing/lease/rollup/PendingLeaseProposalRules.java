package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PendingLeaseProposalRules {
    private PendingLeaseProposalRules() {}

    public static PendingLeaseProposalValidator defaultPendingLeaseProposalValidator() {
        return new PendingLeaseProposalValidator(
                new ArrayList<>(List.of(
                        new PendingLeaseProposalAllowedTitleRule(new ArrayList<>(List.of("tiered", "capped", "legacy"))),
                        new PendingLeaseProposalTitleLengthRule(64),
                        new PendingLeaseProposalBudgetRangeRule(1.9, 1234.2),
                        new PendingLeaseProposalDurationMinutesRangeRule(80, 3600),
                        new PendingLeaseProposalRequiredCodeRule("pending lease proposal needs this field"),
                        new PendingLeaseProposalRequiredRegionRule("pending lease proposal needs a value"))));
    }
}
