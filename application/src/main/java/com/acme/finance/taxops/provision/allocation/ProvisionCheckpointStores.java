package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionCheckpointStores {
    private ProvisionCheckpointStores() {}

    public static ProvisionCheckpointStore newMemoryProvisionCheckpointStore() {
        return new MemoryProvisionCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionCheckpointStore newCachedProvisionCheckpointStore(ProvisionCheckpointStore inner, int ttl, Clock clock) {
        return new CachedProvisionCheckpointStore(
                inner,
                Caches.<ProvisionCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ProvisionCheckpoint> findProvisionCheckpoints(ProvisionCheckpointStore store, ProvisionCheckpointQuery query) {
        return query.apply(store.list());
    }
}
