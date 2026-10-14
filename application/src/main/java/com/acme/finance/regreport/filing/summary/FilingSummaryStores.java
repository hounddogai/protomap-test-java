package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingSummaryStores {
    private FilingSummaryStores() {}

    public static FilingSummaryStore newMemoryFilingSummaryStore() {
        return new MemoryFilingSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingSummaryStore newCachedFilingSummaryStore(FilingSummaryStore inner, int ttl, Clock clock) {
        return new CachedFilingSummaryStore(inner, Caches.<FilingSummary>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingSummary> findFilingSummaries(FilingSummaryStore store, FilingSummaryQuery query) {
        return query.apply(store.list());
    }
}
