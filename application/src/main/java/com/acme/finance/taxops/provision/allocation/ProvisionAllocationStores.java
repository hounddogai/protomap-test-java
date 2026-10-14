package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionAllocationStores {
    private ProvisionAllocationStores() {}

    public static ProvisionAllocationStore newMemoryProvisionAllocationStore() {
        return new MemoryProvisionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionAllocationStore newCachedProvisionAllocationStore(ProvisionAllocationStore inner, int ttl, Clock clock) {
        return new CachedProvisionAllocationStore(
                inner,
                Caches.<ProvisionAllocation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ProvisionAllocation> findProvisionAllocations(ProvisionAllocationStore store, ProvisionAllocationQuery query) {
        return query.apply(store.list());
    }
}
