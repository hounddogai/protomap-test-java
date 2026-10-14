package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptivePurchaseCardBundleEngines {
    private AdaptivePurchaseCardBundleEngines() {}

    public static AdaptivePurchaseCardBundleEngine defaultAdaptivePurchaseCardBundleEngine(Registry flags) {
        return new AdaptivePurchaseCardBundleEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptivePurchaseCardBundleAdjuster(0.05),
                        new FlaggedAdaptivePurchaseCardBundleAdjuster(flags, "adaptive-purchase-card-bundle-batched", 8.9),
                        new PercentAdaptivePurchaseCardBundleAdjuster(23.4),
                        new TieredAdaptivePurchaseCardBundleAdjuster(
                                new ArrayList<>(List.of(235.0, 5887.0, 9029.0, 9991.0)),
                                new ArrayList<>(List.of(1.13, 1.18, 0.83, 0.87))),
                        new MinimumAdaptivePurchaseCardBundleAdjuster(33.0),
                        new CapAdaptivePurchaseCardBundleAdjuster(45930.0))),
                new ArrayList<>(),
                0.7,
                15419.3);
    }
}
