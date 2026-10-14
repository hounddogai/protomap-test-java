package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public final class LeaseRollupRules {
    private LeaseRollupRules() {}

    public static LeaseRollupValidator defaultLeaseRollupValidator() {
        return new LeaseRollupValidator(
                new ArrayList<>(List.of(
                        new LeaseRollupDurationMinutesRangeRule(80, 3600),
                        new LeaseRollupCodePrefixRule("Q"),
                        new LeaseRollupExposureRangeRule(2.1, 1805.9),
                        new LeaseRollupMinimumRangeRule(1.6, 2372.1),
                        new LeaseRollupRequiredNameRule("lease rollup needs this field"))));
    }
}
