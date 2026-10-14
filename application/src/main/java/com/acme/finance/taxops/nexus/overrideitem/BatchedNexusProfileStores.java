package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedNexusProfileStores {
    private BatchedNexusProfileStores() {}

    public static BatchedNexusProfileStore newMemoryBatchedNexusProfileStore() {
        return new MemoryBatchedNexusProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedNexusProfileStore newCachedBatchedNexusProfileStore(BatchedNexusProfileStore inner, int ttl, Clock clock) {
        return new CachedBatchedNexusProfileStore(
                inner,
                Caches.<BatchedNexusProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedNexusProfile> findBatchedNexusProfiles(BatchedNexusProfileStore store, BatchedNexusProfileQuery query) {
        return query.apply(store.list());
    }
}
