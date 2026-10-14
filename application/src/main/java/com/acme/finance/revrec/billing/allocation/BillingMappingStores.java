package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingMappingStores {
    private BillingMappingStores() {}

    public static BillingMappingStore newMemoryBillingMappingStore() {
        return new MemoryBillingMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingMappingStore newCachedBillingMappingStore(BillingMappingStore inner, int ttl, Clock clock) {
        return new CachedBillingMappingStore(inner, Caches.<BillingMapping>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BillingMapping> findBillingMappings(BillingMappingStore store, BillingMappingQuery query) {
        return query.apply(store.list());
    }
}
