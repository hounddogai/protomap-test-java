package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAllocationOverrideStores {
    private TieredAllocationOverrideStores() {}

    public static TieredAllocationOverrideStore newMemoryTieredAllocationOverrideStore() {
        return new MemoryTieredAllocationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAllocationOverrideStore newCachedTieredAllocationOverrideStore(TieredAllocationOverrideStore inner, int ttl, Clock clock) {
        return new CachedTieredAllocationOverrideStore(
                inner,
                Caches.<TieredAllocationOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredAllocationOverride> findTieredAllocationOverrides(TieredAllocationOverrideStore store, TieredAllocationOverrideQuery query) {
        return query.apply(store.list());
    }
}
