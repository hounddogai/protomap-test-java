package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledLeaseEstimateRules {
    private ScheduledLeaseEstimateRules() {}

    public static ScheduledLeaseEstimateValidator defaultScheduledLeaseEstimateValidator() {
        return new ScheduledLeaseEstimateValidator(
                new ArrayList<>(List.of(
                        new ScheduledLeaseEstimateThresholdRangeRule(3.8, 771.6),
                        new ScheduledLeaseEstimateRequiredCodeRule("scheduled lease estimate needs an entry"),
                        new ScheduledLeaseEstimateRequiredUnitRule("scheduled lease estimate needs an entry"),
                        new ScheduledLeaseEstimateAllowedCodeRule(new ArrayList<>(List.of("primary", "strict", "capped"))),
                        new ScheduledLeaseEstimateLabelLengthRule(32))));
    }
}
