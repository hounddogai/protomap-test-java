package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultRenewalSummaryStores {
    private DefaultRenewalSummaryStores() {}

    public static DefaultRenewalSummaryStore newMemoryDefaultRenewalSummaryStore() {
        return new MemoryDefaultRenewalSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultRenewalSummaryStore newCachedDefaultRenewalSummaryStore(DefaultRenewalSummaryStore inner, int ttl, Clock clock) {
        return new CachedDefaultRenewalSummaryStore(
                inner,
                Caches.<DefaultRenewalSummary>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultRenewalSummary> findDefaultRenewalSummaries(DefaultRenewalSummaryStore store, DefaultRenewalSummaryQuery query) {
        return query.apply(store.list());
    }
}
