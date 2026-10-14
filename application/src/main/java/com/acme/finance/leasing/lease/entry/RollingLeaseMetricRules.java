package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public final class RollingLeaseMetricRules {
    private RollingLeaseMetricRules() {}

    public static RollingLeaseMetricValidator defaultRollingLeaseMetricValidator() {
        return new RollingLeaseMetricValidator(
                new ArrayList<>(List.of(
                        new RollingLeaseMetricRequiredTitleRule("rolling lease metric needs a value"),
                        new RollingLeaseMetricCodePrefixRule("X"),
                        new RollingLeaseMetricStartsAtRangeRule(1000, 86400))));
    }
}
