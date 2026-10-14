package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingProvisionCycleStores {
    private PendingProvisionCycleStores() {}

    public static PendingProvisionCycleStore newMemoryPendingProvisionCycleStore() {
        return new MemoryPendingProvisionCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingProvisionCycleStore newCachedPendingProvisionCycleStore(PendingProvisionCycleStore inner, int ttl, Clock clock) {
        return new CachedPendingProvisionCycleStore(
                inner,
                Caches.<PendingProvisionCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingProvisionCycle> findPendingProvisionCycles(PendingProvisionCycleStore store, PendingProvisionCycleQuery query) {
        return query.apply(store.list());
    }
}
