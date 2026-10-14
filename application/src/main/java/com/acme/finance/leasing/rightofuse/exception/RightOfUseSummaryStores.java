package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseSummaryStores {
    private RightOfUseSummaryStores() {}

    public static RightOfUseSummaryStore newMemoryRightOfUseSummaryStore() {
        return new MemoryRightOfUseSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseSummaryStore newCachedRightOfUseSummaryStore(RightOfUseSummaryStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseSummaryStore(inner, Caches.<RightOfUseSummary>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseSummary> findRightOfUseSummaries(RightOfUseSummaryStore store, RightOfUseSummaryQuery query) {
        return query.apply(store.list());
    }
}
