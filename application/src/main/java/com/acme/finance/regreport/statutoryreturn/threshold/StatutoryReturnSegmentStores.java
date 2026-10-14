package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnSegmentStores {
    private StatutoryReturnSegmentStores() {}

    public static StatutoryReturnSegmentStore newMemoryStatutoryReturnSegmentStore() {
        return new MemoryStatutoryReturnSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnSegmentStore newCachedStatutoryReturnSegmentStore(StatutoryReturnSegmentStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnSegmentStore(
                inner,
                Caches.<StatutoryReturnSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnSegment> findStatutoryReturnSegments(StatutoryReturnSegmentStore store, StatutoryReturnSegmentQuery query) {
        return query.apply(store.list());
    }
}
