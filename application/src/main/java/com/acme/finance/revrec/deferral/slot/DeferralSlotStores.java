package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralSlotStores {
    private DeferralSlotStores() {}

    public static DeferralSlotStore newMemoryDeferralSlotStore() {
        return new MemoryDeferralSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralSlotStore newCachedDeferralSlotStore(DeferralSlotStore inner, int ttl, Clock clock) {
        return new CachedDeferralSlotStore(inner, Caches.<DeferralSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DeferralSlot> findDeferralSlots(DeferralSlotStore store, DeferralSlotQuery query) {
        return query.apply(store.list());
    }
}
