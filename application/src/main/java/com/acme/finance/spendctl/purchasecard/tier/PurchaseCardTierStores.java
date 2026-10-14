package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardTierStores {
    private PurchaseCardTierStores() {}

    public static PurchaseCardTierStore newMemoryPurchaseCardTierStore() {
        return new MemoryPurchaseCardTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardTierStore newCachedPurchaseCardTierStore(PurchaseCardTierStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardTierStore(inner, Caches.<PurchaseCardTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardTier> findPurchaseCardTiers(PurchaseCardTierStore store, PurchaseCardTierQuery query) {
        return query.apply(store.list());
    }
}
