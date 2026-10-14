package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseRollupRules {
    private ManualLeaseRollupRules() {}

    public static ManualLeaseRollupValidator defaultManualLeaseRollupValidator() {
        return new ManualLeaseRollupValidator(
                new ArrayList<>(List.of(
                        new ManualLeaseRollupRequiredNameRule("manual lease rollup needs this field"),
                        new ManualLeaseRollupGraceDaysRangeRule(120, 1000),
                        new ManualLeaseRollupRequiredCountryRule("manual lease rollup needs an entry"))));
    }
}
