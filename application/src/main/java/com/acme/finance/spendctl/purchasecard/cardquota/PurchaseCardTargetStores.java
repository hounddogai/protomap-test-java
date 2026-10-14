package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardTargetStores {
    private PurchaseCardTargetStores() {}

    public static PurchaseCardTargetStore newMemoryPurchaseCardTargetStore() {
        return new MemoryPurchaseCardTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardTargetStore newCachedPurchaseCardTargetStore(PurchaseCardTargetStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardTargetStore(inner, Caches.<PurchaseCardTarget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardTarget> findPurchaseCardTargets(PurchaseCardTargetStore store, PurchaseCardTargetQuery query) {
        return query.apply(store.list());
    }
}
