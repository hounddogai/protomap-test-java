package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralBatchStores {
    private CollateralBatchStores() {}

    public static CollateralBatchStore newMemoryCollateralBatchStore() {
        return new MemoryCollateralBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralBatchStore newCachedCollateralBatchStore(CollateralBatchStore inner, int ttl, Clock clock) {
        return new CachedCollateralBatchStore(inner, Caches.<CollateralBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CollateralBatch> findCollateralBatches(CollateralBatchStore store, CollateralBatchQuery query) {
        return query.apply(store.list());
    }
}
