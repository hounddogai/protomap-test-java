package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCollateralBatchStores {
    private RollingCollateralBatchStores() {}

    public static RollingCollateralBatchStore newMemoryRollingCollateralBatchStore() {
        return new MemoryRollingCollateralBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCollateralBatchStore newCachedRollingCollateralBatchStore(RollingCollateralBatchStore inner, int ttl, Clock clock) {
        return new CachedRollingCollateralBatchStore(
                inner,
                Caches.<RollingCollateralBatch>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingCollateralBatch> findRollingCollateralBatches(RollingCollateralBatchStore store, RollingCollateralBatchQuery query) {
        return query.apply(store.list());
    }
}
