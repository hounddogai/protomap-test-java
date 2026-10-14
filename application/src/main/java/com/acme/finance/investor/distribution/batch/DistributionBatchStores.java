package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionBatchStores {
    private DistributionBatchStores() {}

    public static DistributionBatchStore newMemoryDistributionBatchStore() {
        return new MemoryDistributionBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionBatchStore newCachedDistributionBatchStore(DistributionBatchStore inner, int ttl, Clock clock) {
        return new CachedDistributionBatchStore(inner, Caches.<DistributionBatch>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DistributionBatch> findDistributionBatches(DistributionBatchStore store, DistributionBatchQuery query) {
        return query.apply(store.list());
    }
}
