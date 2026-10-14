package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualAllocationOverrideStores {
    private ManualAllocationOverrideStores() {}

    public static ManualAllocationOverrideStore newMemoryManualAllocationOverrideStore() {
        return new MemoryManualAllocationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualAllocationOverrideStore newCachedManualAllocationOverrideStore(ManualAllocationOverrideStore inner, int ttl, Clock clock) {
        return new CachedManualAllocationOverrideStore(
                inner,
                Caches.<ManualAllocationOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualAllocationOverride> findManualAllocationOverrides(ManualAllocationOverrideStore store, ManualAllocationOverrideQuery query) {
        return query.apply(store.list());
    }
}
