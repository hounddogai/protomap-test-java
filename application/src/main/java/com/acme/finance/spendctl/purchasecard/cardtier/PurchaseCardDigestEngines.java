package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardDigestEngines {
    private PurchaseCardDigestEngines() {}

    public static PurchaseCardDigestEngine defaultPurchaseCardDigestEngine(Registry flags) {
        return new PurchaseCardDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedPurchaseCardDigestAdjuster(flags, "purchase-card-digest-capped", -0.1),
                        new MinimumPurchaseCardDigestAdjuster(33.7),
                        new PurchaseCardDigestBudgetOffsetAdjuster(0.45),
                        new TieredPurchaseCardDigestAdjuster(
                                new ArrayList<>(List.of(2119.0, 3408.0)),
                                new ArrayList<>(List.of(0.99, 1.04))),
                        new ChannelPurchaseCardDigestAdjuster(new HashMap<>(Map.of("retail", 0.92))),
                        new PercentPurchaseCardDigestAdjuster(22.3))),
                new ArrayList<>(),
                4.8,
                4809.6);
    }
}
