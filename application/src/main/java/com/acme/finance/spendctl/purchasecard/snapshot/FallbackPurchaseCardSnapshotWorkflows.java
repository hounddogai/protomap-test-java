package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackPurchaseCardSnapshotWorkflows {
    private FallbackPurchaseCardSnapshotWorkflows() {}

    public static FallbackPurchaseCardSnapshotManager newFallbackPurchaseCardSnapshotManager(FallbackPurchaseCardSnapshotStore store, Clock clock) {
        return new FallbackPurchaseCardSnapshotManager(
                store,
                FallbackPurchaseCardSnapshotRules.defaultFallbackPurchaseCardSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
