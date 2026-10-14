package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralAllocationStores {
    private DeferralAllocationStores() {}

    public static DeferralAllocationStore newMemoryDeferralAllocationStore() {
        return new MemoryDeferralAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralAllocationStore newCachedDeferralAllocationStore(DeferralAllocationStore inner, int ttl, Clock clock) {
        return new CachedDeferralAllocationStore(inner, Caches.<DeferralAllocation>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DeferralAllocation> findDeferralAllocations(DeferralAllocationStore store, DeferralAllocationQuery query) {
        return query.apply(store.list());
    }
}
