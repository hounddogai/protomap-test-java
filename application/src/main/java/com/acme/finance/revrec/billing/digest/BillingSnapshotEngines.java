package com.acme.finance.revrec.billing.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BillingSnapshotEngines {
    private BillingSnapshotEngines() {}

    public static BillingSnapshotEngine defaultBillingSnapshotEngine(Registry flags) {
        return new BillingSnapshotEngine(
                new ArrayList<>(List.of(
                        new CapBillingSnapshotAdjuster(982.0),
                        new FlaggedBillingSnapshotAdjuster(flags, "billing-snapshot-strict", -1.1),
                        new PercentBillingSnapshotAdjuster(9.5),
                        new TieredBillingSnapshotAdjuster(
                                new ArrayList<>(List.of(655.0, 708.0, 1304.0)),
                                new ArrayList<>(List.of(1.02, 1.18, 1.13))))),
                new ArrayList<>(),
                2.3,
                99234.1);
    }
}
