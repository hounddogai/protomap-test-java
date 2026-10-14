package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public final class CappedDistributionProposalRules {
    private CappedDistributionProposalRules() {}

    public static CappedDistributionProposalValidator defaultCappedDistributionProposalValidator() {
        return new CappedDistributionProposalValidator(
                new ArrayList<>(List.of(
                        new CappedDistributionProposalLedgerCodeLengthRule(255),
                        new CappedDistributionProposalAmountRangeRule(2.2, 4583.8),
                        new CappedDistributionProposalInterestRateRangeRule(2.3, 3616.8),
                        new CappedDistributionProposalRevisionRangeRule(86400, 86400),
                        new CappedDistributionProposalAllowedLedgerCodeRule(new ArrayList<>(List.of("seasonal"))))));
    }
}
