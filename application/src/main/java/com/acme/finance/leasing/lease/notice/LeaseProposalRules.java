package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public final class LeaseProposalRules {
    private LeaseProposalRules() {}

    public static LeaseProposalValidator defaultLeaseProposalValidator() {
        return new LeaseProposalValidator(
                new ArrayList<>(List.of(
                        new LeaseProposalInterestRateRangeRule(0.9, 2704.0),
                        new LeaseProposalAllowedSummaryRule(new ArrayList<>(List.of("scheduled"))),
                        new LeaseProposalActiveGuardRule(1000),
                        new LeaseProposalSummaryLengthRule(86400),
                        new LeaseProposalRequiredCodeRule("lease proposal needs an entry"),
                        new LeaseProposalRequiredSummaryRule("lease proposal needs this field"))));
    }
}
