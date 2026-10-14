package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledPurchaseCardCheckpointWorkflows {
    private ScheduledPurchaseCardCheckpointWorkflows() {}

    public static ScheduledPurchaseCardCheckpointDesk newScheduledPurchaseCardCheckpointDesk(ScheduledPurchaseCardCheckpointStore store, Clock clock) {
        return new ScheduledPurchaseCardCheckpointDesk(
                store,
                ScheduledPurchaseCardCheckpointRules.defaultScheduledPurchaseCardCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
