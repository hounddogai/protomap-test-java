package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedWithholdingThresholdStores {
    private BatchedWithholdingThresholdStores() {}

    public static BatchedWithholdingThresholdStore newMemoryBatchedWithholdingThresholdStore() {
        return new MemoryBatchedWithholdingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedWithholdingThresholdStore newCachedBatchedWithholdingThresholdStore(BatchedWithholdingThresholdStore inner, int ttl, Clock clock) {
        return new CachedBatchedWithholdingThresholdStore(
                inner,
                Caches.<BatchedWithholdingThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedWithholdingThreshold> findBatchedWithholdingThresholds(BatchedWithholdingThresholdStore store, BatchedWithholdingThresholdQuery query) {
        return query.apply(store.list());
    }
}
