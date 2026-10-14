package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictProvisionSummaryStores {
    private StrictProvisionSummaryStores() {}

    public static StrictProvisionSummaryStore newMemoryStrictProvisionSummaryStore() {
        return new MemoryStrictProvisionSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictProvisionSummaryStore newCachedStrictProvisionSummaryStore(StrictProvisionSummaryStore inner, int ttl, Clock clock) {
        return new CachedStrictProvisionSummaryStore(
                inner,
                Caches.<StrictProvisionSummary>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictProvisionSummary> findStrictProvisionSummaries(StrictProvisionSummaryStore store, StrictProvisionSummaryQuery query) {
        return query.apply(store.list());
    }
}
