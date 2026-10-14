package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackPurchaseCardTierWorkflows {
    private FallbackPurchaseCardTierWorkflows() {}

    public static FallbackPurchaseCardTierCoordinator newFallbackPurchaseCardTierCoordinator(FallbackPurchaseCardTierStore store, Clock clock) {
        return new FallbackPurchaseCardTierCoordinator(
                store,
                FallbackPurchaseCardTierRules.defaultFallbackPurchaseCardTierValidator(),
                clock,
                new ArrayList<>());
    }
}
