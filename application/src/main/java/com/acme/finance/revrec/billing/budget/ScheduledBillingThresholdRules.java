package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledBillingThresholdRules {
    private ScheduledBillingThresholdRules() {}

    public static ScheduledBillingThresholdValidator defaultScheduledBillingThresholdValidator() {
        return new ScheduledBillingThresholdValidator(
                new ArrayList<>(List.of(
                        new ScheduledBillingThresholdSequenceRangeRule(32, 32),
                        new ScheduledBillingThresholdFxRateRangeRule(2.3, 615.6),
                        new ScheduledBillingThresholdBatchSizeRangeRule(1000, 3600))));
    }
}
