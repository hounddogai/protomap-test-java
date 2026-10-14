package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientProvisionCycleStores {
    private LenientProvisionCycleStores() {}

    public static LenientProvisionCycleStore newMemoryLenientProvisionCycleStore() {
        return new MemoryLenientProvisionCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientProvisionCycleStore newCachedLenientProvisionCycleStore(LenientProvisionCycleStore inner, int ttl, Clock clock) {
        return new CachedLenientProvisionCycleStore(
                inner,
                Caches.<LenientProvisionCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientProvisionCycle> findLenientProvisionCycles(LenientProvisionCycleStore store, LenientProvisionCycleQuery query) {
        return query.apply(store.list());
    }
}
