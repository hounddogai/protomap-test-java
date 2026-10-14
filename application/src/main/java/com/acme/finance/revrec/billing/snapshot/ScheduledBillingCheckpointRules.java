package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledBillingCheckpointRules {
    private ScheduledBillingCheckpointRules() {}

    public static ScheduledBillingCheckpointValidator defaultScheduledBillingCheckpointValidator() {
        return new ScheduledBillingCheckpointValidator(
                new ArrayList<>(List.of(
                        new ScheduledBillingCheckpointAllowedSegmentRule(new ArrayList<>(List.of("pending"))),
                        new ScheduledBillingCheckpointLimitRangeRule(32, 1000),
                        new ScheduledBillingCheckpointSegmentLengthRule(86400))));
    }
}
