package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPoolSegmentStores {
    private LegacyPoolSegmentStores() {}

    public static LegacyPoolSegmentStore newMemoryLegacyPoolSegmentStore() {
        return new MemoryLegacyPoolSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPoolSegmentStore newCachedLegacyPoolSegmentStore(LegacyPoolSegmentStore inner, int ttl, Clock clock) {
        return new CachedLegacyPoolSegmentStore(inner, Caches.<LegacyPoolSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LegacyPoolSegment> findLegacyPoolSegments(LegacyPoolSegmentStore store, LegacyPoolSegmentQuery query) {
        return query.apply(store.list());
    }
}
