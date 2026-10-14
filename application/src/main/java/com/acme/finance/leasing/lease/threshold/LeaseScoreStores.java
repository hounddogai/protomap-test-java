package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseScoreStores {
    private LeaseScoreStores() {}

    public static LeaseScoreStore newMemoryLeaseScoreStore() {
        return new MemoryLeaseScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseScoreStore newCachedLeaseScoreStore(LeaseScoreStore inner, int ttl, Clock clock) {
        return new CachedLeaseScoreStore(inner, Caches.<LeaseScore>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LeaseScore> findLeaseScores(LeaseScoreStore store, LeaseScoreQuery query) {
        return query.apply(store.list());
    }
}
