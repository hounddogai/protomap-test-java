package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyBillingSnapshotWorkflows {
    private LegacyBillingSnapshotWorkflows() {}

    public static LegacyBillingSnapshotDesk newLegacyBillingSnapshotDesk(LegacyBillingSnapshotStore store, Clock clock) {
        return new LegacyBillingSnapshotDesk(
                store,
                LegacyBillingSnapshotRules.defaultLegacyBillingSnapshotValidator(),
                clock,
                new ArrayList<>(),
                LegacyBillingSnapshotEngines.defaultLegacyBillingSnapshotEngine());
    }
}
