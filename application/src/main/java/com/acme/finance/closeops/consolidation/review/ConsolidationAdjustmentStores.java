package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationAdjustmentStores {
    private ConsolidationAdjustmentStores() {}

    public static ConsolidationAdjustmentStore newMemoryConsolidationAdjustmentStore() {
        return new MemoryConsolidationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationAdjustmentStore newCachedConsolidationAdjustmentStore(ConsolidationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedConsolidationAdjustmentStore(
                inner,
                Caches.<ConsolidationAdjustment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationAdjustment> findConsolidationAdjustments(ConsolidationAdjustmentStore store, ConsolidationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
