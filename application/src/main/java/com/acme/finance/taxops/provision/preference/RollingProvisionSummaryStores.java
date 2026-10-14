package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingProvisionSummaryStores {
    private RollingProvisionSummaryStores() {}

    public static RollingProvisionSummaryStore newMemoryRollingProvisionSummaryStore() {
        return new MemoryRollingProvisionSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingProvisionSummaryStore newCachedRollingProvisionSummaryStore(RollingProvisionSummaryStore inner, int ttl, Clock clock) {
        return new CachedRollingProvisionSummaryStore(
                inner,
                Caches.<RollingProvisionSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingProvisionSummary> findRollingProvisionSummaries(RollingProvisionSummaryStore store, RollingProvisionSummaryQuery query) {
        return query.apply(store.list());
    }
}
