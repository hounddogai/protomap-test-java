package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalLeaseScoreStores {
    private RegionalLeaseScoreStores() {}

    public static RegionalLeaseScoreStore newMemoryRegionalLeaseScoreStore() {
        return new MemoryRegionalLeaseScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalLeaseScoreStore newCachedRegionalLeaseScoreStore(RegionalLeaseScoreStore inner, int ttl, Clock clock) {
        return new CachedRegionalLeaseScoreStore(inner, Caches.<RegionalLeaseScore>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RegionalLeaseScore> findRegionalLeaseScores(RegionalLeaseScoreStore store, RegionalLeaseScoreQuery query) {
        return query.apply(store.list());
    }
}
