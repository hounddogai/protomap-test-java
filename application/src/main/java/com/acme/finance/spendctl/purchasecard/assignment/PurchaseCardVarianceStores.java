package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardVarianceStores {
    private PurchaseCardVarianceStores() {}

    public static PurchaseCardVarianceStore newMemoryPurchaseCardVarianceStore() {
        return new MemoryPurchaseCardVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardVarianceStore newCachedPurchaseCardVarianceStore(PurchaseCardVarianceStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardVarianceStore(
                inner,
                Caches.<PurchaseCardVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardVariance> findPurchaseCardVariances(PurchaseCardVarianceStore store, PurchaseCardVarianceQuery query) {
        return query.apply(store.list());
    }
}
