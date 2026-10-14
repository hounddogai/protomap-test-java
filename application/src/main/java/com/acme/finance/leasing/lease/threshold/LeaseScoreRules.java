package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public final class LeaseScoreRules {
    private LeaseScoreRules() {}

    public static LeaseScoreValidator defaultLeaseScoreValidator() {
        return new LeaseScoreValidator(
                new ArrayList<>(List.of(
                        new LeaseScoreRegionLengthRule(3600),
                        new LeaseScoreRequiredCodeRule("lease score needs an entry"),
                        new LeaseScoreAllowedRegionRule(new ArrayList<>(List.of("legacy", "global"))),
                        new LeaseScoreLedgerCodeLengthRule(32),
                        new LeaseScoreRequiredRegionRule("lease score needs this field"))));
    }
}
