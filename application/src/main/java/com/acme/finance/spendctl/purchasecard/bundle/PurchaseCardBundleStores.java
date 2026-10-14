package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardBundleStores {
    private PurchaseCardBundleStores() {}

    public static PurchaseCardBundleStore newMemoryPurchaseCardBundleStore() {
        return new MemoryPurchaseCardBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardBundleStore newCachedPurchaseCardBundleStore(PurchaseCardBundleStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardBundleStore(inner, Caches.<PurchaseCardBundle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardBundle> findPurchaseCardBundles(PurchaseCardBundleStore store, PurchaseCardBundleQuery query) {
        return query.apply(store.list());
    }
}
