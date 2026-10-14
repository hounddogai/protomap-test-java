package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDistributionProposalRules {
    private PrimaryDistributionProposalRules() {}

    public static PrimaryDistributionProposalValidator defaultPrimaryDistributionProposalValidator() {
        return new PrimaryDistributionProposalValidator(
                new ArrayList<>(List.of(
                        new PrimaryDistributionProposalTitleLengthRule(32),
                        new PrimaryDistributionProposalRequiredTitleRule("primary distribution proposal needs a value"),
                        new PrimaryDistributionProposalValueDateRangeRule(32, 80),
                        new PrimaryDistributionProposalApprovalLimitRangeRule(6.7, 377.2))));
    }
}
