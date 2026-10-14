package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationSummaryStores {
    private ConsolidationSummaryStores() {}

    public static ConsolidationSummaryStore newMemoryConsolidationSummaryStore() {
        return new MemoryConsolidationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationSummaryStore newCachedConsolidationSummaryStore(ConsolidationSummaryStore inner, int ttl, Clock clock) {
        return new CachedConsolidationSummaryStore(
                inner,
                Caches.<ConsolidationSummary>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationSummary> findConsolidationSummaries(ConsolidationSummaryStore store, ConsolidationSummaryQuery query) {
        return query.apply(store.list());
    }
}
