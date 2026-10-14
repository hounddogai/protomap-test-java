package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredLeaseScoreStores {
    private TieredLeaseScoreStores() {}

    public static TieredLeaseScoreStore newMemoryTieredLeaseScoreStore() {
        return new MemoryTieredLeaseScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredLeaseScoreStore newCachedTieredLeaseScoreStore(TieredLeaseScoreStore inner, int ttl, Clock clock) {
        return new CachedTieredLeaseScoreStore(inner, Caches.<TieredLeaseScore>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TieredLeaseScore> findTieredLeaseScores(TieredLeaseScoreStore store, TieredLeaseScoreQuery query) {
        return query.apply(store.list());
    }
}
