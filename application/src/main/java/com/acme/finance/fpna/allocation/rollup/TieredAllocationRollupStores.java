package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAllocationRollupStores {
    private TieredAllocationRollupStores() {}

    public static TieredAllocationRollupStore newMemoryTieredAllocationRollupStore() {
        return new MemoryTieredAllocationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAllocationRollupStore newCachedTieredAllocationRollupStore(TieredAllocationRollupStore inner, int ttl, Clock clock) {
        return new CachedTieredAllocationRollupStore(
                inner,
                Caches.<TieredAllocationRollup>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredAllocationRollup> findTieredAllocationRollups(TieredAllocationRollupStore store, TieredAllocationRollupQuery query) {
        return query.apply(store.list());
    }
}
