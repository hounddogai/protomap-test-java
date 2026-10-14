package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardCycleStores {
    private PurchaseCardCycleStores() {}

    public static PurchaseCardCycleStore newMemoryPurchaseCardCycleStore() {
        return new MemoryPurchaseCardCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardCycleStore newCachedPurchaseCardCycleStore(PurchaseCardCycleStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardCycleStore(inner, Caches.<PurchaseCardCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardCycle> findPurchaseCardCycles(PurchaseCardCycleStore store, PurchaseCardCycleQuery query) {
        return query.apply(store.list());
    }
}
