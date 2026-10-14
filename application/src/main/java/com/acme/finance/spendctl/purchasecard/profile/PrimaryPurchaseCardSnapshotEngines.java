package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryPurchaseCardSnapshotEngines {
    private PrimaryPurchaseCardSnapshotEngines() {}

    public static PrimaryPurchaseCardSnapshotEngine defaultPrimaryPurchaseCardSnapshotEngine(Registry flags) {
        return new PrimaryPurchaseCardSnapshotEngine(
                new ArrayList<>(List.of(
                        new PrimaryPurchaseCardSnapshotMarginOffsetAdjuster(0.62),
                        new FlaggedPrimaryPurchaseCardSnapshotAdjuster(flags, "primary-purchase-card-snapshot-capped", -2.3),
                        new MinimumPrimaryPurchaseCardSnapshotAdjuster(41.8),
                        new CapPrimaryPurchaseCardSnapshotAdjuster(22924.0))),
                new ArrayList<>(),
                2.3,
                83094.9);
    }
}
