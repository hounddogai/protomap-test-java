package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAllocationEntryStores {
    private WeightedAllocationEntryStores() {}

    public static WeightedAllocationEntryStore newMemoryWeightedAllocationEntryStore() {
        return new MemoryWeightedAllocationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAllocationEntryStore newCachedWeightedAllocationEntryStore(WeightedAllocationEntryStore inner, int ttl, Clock clock) {
        return new CachedWeightedAllocationEntryStore(
                inner,
                Caches.<WeightedAllocationEntry>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAllocationEntry> findWeightedAllocationEntries(WeightedAllocationEntryStore store, WeightedAllocationEntryQuery query) {
        return query.apply(store.list());
    }
}
