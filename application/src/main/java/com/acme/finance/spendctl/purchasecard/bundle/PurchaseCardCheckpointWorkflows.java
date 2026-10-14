package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PurchaseCardCheckpointWorkflows {
    private PurchaseCardCheckpointWorkflows() {}

    public static PurchaseCardCheckpointService newPurchaseCardCheckpointService(PurchaseCardCheckpointStore store, Clock clock) {
        return new PurchaseCardCheckpointService(
                store,
                PurchaseCardCheckpointRules.defaultPurchaseCardCheckpointValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardCheckpointEngines.defaultPurchaseCardCheckpointEngine());
    }
}
