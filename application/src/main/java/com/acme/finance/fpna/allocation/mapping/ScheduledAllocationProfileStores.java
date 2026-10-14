package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledAllocationProfileStores {
    private ScheduledAllocationProfileStores() {}

    public static ScheduledAllocationProfileStore newMemoryScheduledAllocationProfileStore() {
        return new MemoryScheduledAllocationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledAllocationProfileStore newCachedScheduledAllocationProfileStore(ScheduledAllocationProfileStore inner, int ttl, Clock clock) {
        return new CachedScheduledAllocationProfileStore(
                inner,
                Caches.<ScheduledAllocationProfile>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledAllocationProfile> findScheduledAllocationProfiles(ScheduledAllocationProfileStore store, ScheduledAllocationProfileQuery query) {
        return query.apply(store.list());
    }
}
