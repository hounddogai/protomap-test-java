package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictEliminationSegmentStores {
    private StrictEliminationSegmentStores() {}

    public static StrictEliminationSegmentStore newMemoryStrictEliminationSegmentStore() {
        return new MemoryStrictEliminationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictEliminationSegmentStore newCachedStrictEliminationSegmentStore(StrictEliminationSegmentStore inner, int ttl, Clock clock) {
        return new CachedStrictEliminationSegmentStore(
                inner,
                Caches.<StrictEliminationSegment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictEliminationSegment> findStrictEliminationSegments(StrictEliminationSegmentStore store, StrictEliminationSegmentQuery query) {
        return query.apply(store.list());
    }
}
