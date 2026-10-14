package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardManifestEngines {
    private PurchaseCardManifestEngines() {}

    public static PurchaseCardManifestEngine defaultPurchaseCardManifestEngine(Registry flags) {
        return new PurchaseCardManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedPurchaseCardManifestAdjuster(flags, "purchase-card-manifest-global", 0.3),
                        new PurchaseCardManifestAmountOffsetAdjuster(1.33),
                        new CapPurchaseCardManifestAdjuster(29447.0))),
                new ArrayList<>(),
                3.6,
                74582.8);
    }
}
