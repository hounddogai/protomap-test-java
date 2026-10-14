package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveProvisionCheckpointStores {
    private AdaptiveProvisionCheckpointStores() {}

    public static AdaptiveProvisionCheckpointStore newMemoryAdaptiveProvisionCheckpointStore() {
        return new MemoryAdaptiveProvisionCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveProvisionCheckpointStore newCachedAdaptiveProvisionCheckpointStore(AdaptiveProvisionCheckpointStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveProvisionCheckpointStore(
                inner,
                Caches.<AdaptiveProvisionCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveProvisionCheckpoint> findAdaptiveProvisionCheckpoints(AdaptiveProvisionCheckpointStore store, AdaptiveProvisionCheckpointQuery query) {
        return query.apply(store.list());
    }
}
