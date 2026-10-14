package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardBundleEngines {
    private PurchaseCardBundleEngines() {}

    public static PurchaseCardBundleEngine defaultPurchaseCardBundleEngine(Registry flags) {
        return new PurchaseCardBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedPurchaseCardBundleAdjuster(flags, "purchase-card-bundle-pending", 5.4),
                        new PurchaseCardBundleWeightOffsetAdjuster(0.07),
                        new MinimumPurchaseCardBundleAdjuster(15.2),
                        new PercentPurchaseCardBundleAdjuster(-21.9))),
                new ArrayList<>(),
                1.3,
                97308.6);
    }
}
