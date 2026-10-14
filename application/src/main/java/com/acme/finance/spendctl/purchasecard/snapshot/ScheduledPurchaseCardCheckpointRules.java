package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPurchaseCardCheckpointRules {
    private ScheduledPurchaseCardCheckpointRules() {}

    public static ScheduledPurchaseCardCheckpointValidator defaultScheduledPurchaseCardCheckpointValidator() {
        return new ScheduledPurchaseCardCheckpointValidator(
                new ArrayList<>(List.of(
                        new ScheduledPurchaseCardCheckpointAllowedCostCenterRule(new ArrayList<>()),
                        new ScheduledPurchaseCardCheckpointRequiredCodeRule("scheduled purchase card checkpoint needs a value"),
                        new ScheduledPurchaseCardCheckpointInterestRateRangeRule(10.0, 3229.7))));
    }
}
