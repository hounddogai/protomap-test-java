package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardMappingStores {
    private PurchaseCardMappingStores() {}

    public static PurchaseCardMappingStore newMemoryPurchaseCardMappingStore() {
        return new MemoryPurchaseCardMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardMappingStore newCachedPurchaseCardMappingStore(PurchaseCardMappingStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardMappingStore(
                inner,
                Caches.<PurchaseCardMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardMapping> findPurchaseCardMappings(PurchaseCardMappingStore store, PurchaseCardMappingQuery query) {
        return query.apply(store.list());
    }
}
