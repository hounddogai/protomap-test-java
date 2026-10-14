package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAccrualSummaryStores {
    private StrictAccrualSummaryStores() {}

    public static StrictAccrualSummaryStore newMemoryStrictAccrualSummaryStore() {
        return new MemoryStrictAccrualSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAccrualSummaryStore newCachedStrictAccrualSummaryStore(StrictAccrualSummaryStore inner, int ttl, Clock clock) {
        return new CachedStrictAccrualSummaryStore(
                inner,
                Caches.<StrictAccrualSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictAccrualSummary> findStrictAccrualSummaries(StrictAccrualSummaryStore store, StrictAccrualSummaryQuery query) {
        return query.apply(store.list());
    }
}
