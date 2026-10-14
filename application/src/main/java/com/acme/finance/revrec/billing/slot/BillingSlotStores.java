package com.acme.finance.revrec.billing.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingSlotStores {
    private BillingSlotStores() {}

    public static BillingSlotStore newMemoryBillingSlotStore() {
        return new MemoryBillingSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingSlotStore newCachedBillingSlotStore(BillingSlotStore inner, int ttl, Clock clock) {
        return new CachedBillingSlotStore(inner, Caches.<BillingSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<BillingSlot> findBillingSlots(BillingSlotStore store, BillingSlotQuery query) {
        return query.apply(store.list());
    }
}
