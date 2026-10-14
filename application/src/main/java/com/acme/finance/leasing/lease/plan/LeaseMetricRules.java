package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public final class LeaseMetricRules {
    private LeaseMetricRules() {}

    public static LeaseMetricValidator defaultLeaseMetricValidator() {
        return new LeaseMetricValidator(
                new ArrayList<>(List.of(
                        new LeaseMetricCounterpartyLengthRule(64),
                        new LeaseMetricAmountRangeRule(5.9, 4832.8),
                        new LeaseMetricThresholdRangeRule(4.7, 1247.0),
                        new LeaseMetricCodeLengthRule(86400),
                        new LeaseMetricRequiredCodeRule("lease metric needs an entry"),
                        new LeaseMetricAllowedTitleRule(new ArrayList<>()))));
    }
}
