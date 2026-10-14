package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public final class DistributionLedgerRules {
    private DistributionLedgerRules() {}

    public static DistributionLedgerValidator defaultDistributionLedgerValidator() {
        return new DistributionLedgerValidator(
                new ArrayList<>(List.of(
                        new DistributionLedgerRequiredNameRule("distribution ledger needs an entry"),
                        new DistributionLedgerRequiredCodeRule("distribution ledger needs this field"),
                        new DistributionLedgerRetriesRangeRule(32, 255),
                        new DistributionLedgerLabelLengthRule(64))));
    }
}
