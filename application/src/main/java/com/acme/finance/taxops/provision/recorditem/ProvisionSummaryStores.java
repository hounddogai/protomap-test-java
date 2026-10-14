package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionSummaryStores {
    private ProvisionSummaryStores() {}

    public static ProvisionSummaryStore newMemoryProvisionSummaryStore() {
        return new MemoryProvisionSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionSummaryStore newCachedProvisionSummaryStore(ProvisionSummaryStore inner, int ttl, Clock clock) {
        return new CachedProvisionSummaryStore(inner, Caches.<ProvisionSummary>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionSummary> findProvisionSummaries(ProvisionSummaryStore store, ProvisionSummaryQuery query) {
        return query.apply(store.list());
    }
}
