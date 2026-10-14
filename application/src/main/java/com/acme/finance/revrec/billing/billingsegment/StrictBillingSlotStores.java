package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictBillingSlotStores {
    private StrictBillingSlotStores() {}

    public static StrictBillingSlotStore newMemoryStrictBillingSlotStore() {
        return new MemoryStrictBillingSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictBillingSlotStore newCachedStrictBillingSlotStore(StrictBillingSlotStore inner, int ttl, Clock clock) {
        return new CachedStrictBillingSlotStore(inner, Caches.<StrictBillingSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<StrictBillingSlot> findStrictBillingSlots(StrictBillingSlotStore store, StrictBillingSlotQuery query) {
        return query.apply(store.list());
    }
}
