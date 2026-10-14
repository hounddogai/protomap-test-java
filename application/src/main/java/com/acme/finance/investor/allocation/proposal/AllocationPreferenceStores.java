package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationPreferenceStores {
    private AllocationPreferenceStores() {}

    public static AllocationPreferenceStore newMemoryAllocationPreferenceStore() {
        return new MemoryAllocationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationPreferenceStore newCachedAllocationPreferenceStore(AllocationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedAllocationPreferenceStore(
                inner,
                Caches.<AllocationPreference>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AllocationPreference> findAllocationPreferences(AllocationPreferenceStore store, AllocationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
