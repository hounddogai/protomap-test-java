package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackPurchaseCardPolicyEngines {
    private FallbackPurchaseCardPolicyEngines() {}

    public static FallbackPurchaseCardPolicyEngine defaultFallbackPurchaseCardPolicyEngine(Registry flags) {
        return new FallbackPurchaseCardPolicyEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackPurchaseCardPolicyAdjuster(48.4),
                        new RoundingFallbackPurchaseCardPolicyAdjuster(5.0),
                        new FlaggedFallbackPurchaseCardPolicyAdjuster(flags, "fallback-purchase-card-policy-default", -5.9),
                        new PercentFallbackPurchaseCardPolicyAdjuster(-0.9),
                        new TieredFallbackPurchaseCardPolicyAdjuster(
                                new ArrayList<>(List.of(2169.0, 2860.0, 9119.0, 9904.0)),
                                new ArrayList<>(List.of(1.1, 0.94, 0.83, 1.11))),
                        new CapFallbackPurchaseCardPolicyAdjuster(11347.0))),
                new ArrayList<>(),
                0.9,
                68424.6);
    }
}
