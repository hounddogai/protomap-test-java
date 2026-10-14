package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardEntryEngines {
    private PurchaseCardEntryEngines() {}

    public static PurchaseCardEntryEngine defaultPurchaseCardEntryEngine(Registry flags) {
        return new PurchaseCardEntryEngine(
                new ArrayList<>(List.of(
                        new RoundingPurchaseCardEntryAdjuster(0.25),
                        new MinimumPurchaseCardEntryAdjuster(10.4),
                        new CapPurchaseCardEntryAdjuster(24203.0),
                        new TieredPurchaseCardEntryAdjuster(
                                new ArrayList<>(List.of(5221.0, 7830.0, 8429.0)),
                                new ArrayList<>(List.of(0.98, 0.86, 1.05))),
                        new FlaggedPurchaseCardEntryAdjuster(flags, "purchase-card-entry-strict", -0.2))),
                new ArrayList<>(),
                1.9,
                94600.9);
    }
}
