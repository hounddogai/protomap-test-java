package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardGroupStores {
    private PurchaseCardGroupStores() {}

    public static PurchaseCardGroupStore newMemoryPurchaseCardGroupStore() {
        return new MemoryPurchaseCardGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardGroupStore newCachedPurchaseCardGroupStore(PurchaseCardGroupStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardGroupStore(inner, Caches.<PurchaseCardGroup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardGroup> findPurchaseCardGroups(PurchaseCardGroupStore store, PurchaseCardGroupQuery query) {
        return query.apply(store.list());
    }
}
