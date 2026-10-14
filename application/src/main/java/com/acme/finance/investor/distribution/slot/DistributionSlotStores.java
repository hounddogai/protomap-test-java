package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionSlotStores {
    private DistributionSlotStores() {}

    public static DistributionSlotStore newMemoryDistributionSlotStore() {
        return new MemoryDistributionSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionSlotStore newCachedDistributionSlotStore(DistributionSlotStore inner, int ttl, Clock clock) {
        return new CachedDistributionSlotStore(inner, Caches.<DistributionSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DistributionSlot> findDistributionSlots(DistributionSlotStore store, DistributionSlotQuery query) {
        return query.apply(store.list());
    }
}
