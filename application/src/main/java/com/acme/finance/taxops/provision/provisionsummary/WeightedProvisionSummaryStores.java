package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedProvisionSummaryStores {
    private WeightedProvisionSummaryStores() {}

    public static WeightedProvisionSummaryStore newMemoryWeightedProvisionSummaryStore() {
        return new MemoryWeightedProvisionSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedProvisionSummaryStore newCachedWeightedProvisionSummaryStore(WeightedProvisionSummaryStore inner, int ttl, Clock clock) {
        return new CachedWeightedProvisionSummaryStore(
                inner,
                Caches.<WeightedProvisionSummary>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedProvisionSummary> findWeightedProvisionSummaries(WeightedProvisionSummaryStore store, WeightedProvisionSummaryQuery query) {
        return query.apply(store.list());
    }
}
