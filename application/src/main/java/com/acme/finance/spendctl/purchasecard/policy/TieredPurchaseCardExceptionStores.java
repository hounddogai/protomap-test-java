package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPurchaseCardExceptionStores {
    private TieredPurchaseCardExceptionStores() {}

    public static TieredPurchaseCardExceptionStore newMemoryTieredPurchaseCardExceptionStore() {
        return new MemoryTieredPurchaseCardExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPurchaseCardExceptionStore newCachedTieredPurchaseCardExceptionStore(TieredPurchaseCardExceptionStore inner, int ttl, Clock clock) {
        return new CachedTieredPurchaseCardExceptionStore(
                inner,
                Caches.<TieredPurchaseCardException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredPurchaseCardException> findTieredPurchaseCardExceptions(TieredPurchaseCardExceptionStore store, TieredPurchaseCardExceptionQuery query) {
        return query.apply(store.list());
    }
}
