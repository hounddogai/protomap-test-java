package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAllocationDigestRules {
    private ScheduledAllocationDigestRules() {}

    public static ScheduledAllocationDigestValidator defaultScheduledAllocationDigestValidator() {
        return new ScheduledAllocationDigestValidator(
                new ArrayList<>(List.of(
                        new ScheduledAllocationDigestRequiredCodeRule("scheduled allocation digest needs an entry"),
                        new ScheduledAllocationDigestNameLengthRule(1000),
                        new ScheduledAllocationDigestRequiredNameRule("scheduled allocation digest needs this field"),
                        new ScheduledAllocationDigestRequiredSummaryRule("scheduled allocation digest needs this field"),
                        new ScheduledAllocationDigestAllowedSummaryRule(
                                new ArrayList<>(List.of("default", "tiered", "lenient"))))));
    }
}
