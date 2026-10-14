package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceAdjustmentStores {
    private VarianceAdjustmentStores() {}

    public static VarianceAdjustmentStore newMemoryVarianceAdjustmentStore() {
        return new MemoryVarianceAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceAdjustmentStore newCachedVarianceAdjustmentStore(VarianceAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedVarianceAdjustmentStore(inner, Caches.<VarianceAdjustment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VarianceAdjustment> findVarianceAdjustments(VarianceAdjustmentStore store, VarianceAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
