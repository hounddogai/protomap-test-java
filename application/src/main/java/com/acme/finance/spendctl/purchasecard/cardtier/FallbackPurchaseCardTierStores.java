package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPurchaseCardTierStores {
    private FallbackPurchaseCardTierStores() {}

    public static FallbackPurchaseCardTierStore newMemoryFallbackPurchaseCardTierStore() {
        return new MemoryFallbackPurchaseCardTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPurchaseCardTierStore newCachedFallbackPurchaseCardTierStore(FallbackPurchaseCardTierStore inner, int ttl, Clock clock) {
        return new CachedFallbackPurchaseCardTierStore(
                inner,
                Caches.<FallbackPurchaseCardTier>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPurchaseCardTier> findFallbackPurchaseCardTiers(FallbackPurchaseCardTierStore store, FallbackPurchaseCardTierQuery query) {
        return query.apply(store.list());
    }
}
