package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public final class DistributionProposalRules {
    private DistributionProposalRules() {}

    public static DistributionProposalValidator defaultDistributionProposalValidator() {
        return new DistributionProposalValidator(
                new ArrayList<>(List.of(
                        new DistributionProposalRetriesRangeRule(16, 255),
                        new DistributionProposalArchivedGuardRule(255),
                        new DistributionProposalLabelLengthRule(3600),
                        new DistributionProposalRevisionRangeRule(16, 80),
                        new DistributionProposalRequiredLabelRule("distribution proposal needs this field"))));
    }
}
