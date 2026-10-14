package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionEntryStores {
    private DistributionEntryStores() {}

    public static DistributionEntryStore newMemoryDistributionEntryStore() {
        return new MemoryDistributionEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionEntryStore newCachedDistributionEntryStore(DistributionEntryStore inner, int ttl, Clock clock) {
        return new CachedDistributionEntryStore(inner, Caches.<DistributionEntry>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DistributionEntry> findDistributionEntries(DistributionEntryStore store, DistributionEntryQuery query) {
        return query.apply(store.list());
    }
}
