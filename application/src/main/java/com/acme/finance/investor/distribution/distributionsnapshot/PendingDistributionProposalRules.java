package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class PendingDistributionProposalRules {
    private PendingDistributionProposalRules() {}

    public static PendingDistributionProposalValidator defaultPendingDistributionProposalValidator() {
        return new PendingDistributionProposalValidator(
                new ArrayList<>(List.of(
                        new PendingDistributionProposalCodePrefixRule("REF"),
                        new PendingDistributionProposalAllowedTitleRule(new ArrayList<>()),
                        new PendingDistributionProposalLimitRangeRule(80, 255),
                        new PendingDistributionProposalRequiredPhoneRule("pending distribution proposal needs this field"),
                        new PendingDistributionProposalDurationMinutesRangeRule(16, 80))));
    }
}
