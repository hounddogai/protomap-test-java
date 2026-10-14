package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionRecordStores {
    private DistributionRecordStores() {}

    public static DistributionRecordStore newMemoryDistributionRecordStore() {
        return new MemoryDistributionRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionRecordStore newCachedDistributionRecordStore(DistributionRecordStore inner, int ttl, Clock clock) {
        return new CachedDistributionRecordStore(inner, Caches.<DistributionRecord>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DistributionRecord> findDistributionRecords(DistributionRecordStore store, DistributionRecordQuery query) {
        return query.apply(store.list());
    }
}
