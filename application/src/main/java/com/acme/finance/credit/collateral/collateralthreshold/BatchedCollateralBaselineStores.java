package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCollateralBaselineStores {
    private BatchedCollateralBaselineStores() {}

    public static BatchedCollateralBaselineStore newMemoryBatchedCollateralBaselineStore() {
        return new MemoryBatchedCollateralBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCollateralBaselineStore newCachedBatchedCollateralBaselineStore(BatchedCollateralBaselineStore inner, int ttl, Clock clock) {
        return new CachedBatchedCollateralBaselineStore(
                inner,
                Caches.<BatchedCollateralBaseline>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCollateralBaseline> findBatchedCollateralBaselines(BatchedCollateralBaselineStore store, BatchedCollateralBaselineQuery query) {
        return query.apply(store.list());
    }
}
