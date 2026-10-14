package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardWindowStores {
    private PurchaseCardWindowStores() {}

    public static PurchaseCardWindowStore newMemoryPurchaseCardWindowStore() {
        return new MemoryPurchaseCardWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardWindowStore newCachedPurchaseCardWindowStore(PurchaseCardWindowStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardWindowStore(inner, Caches.<PurchaseCardWindow>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardWindow> findPurchaseCardWindows(PurchaseCardWindowStore store, PurchaseCardWindowQuery query) {
        return query.apply(store.list());
    }
}
