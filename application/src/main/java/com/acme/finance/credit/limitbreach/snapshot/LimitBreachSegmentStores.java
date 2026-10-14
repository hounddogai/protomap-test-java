package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachSegmentStores {
    private LimitBreachSegmentStores() {}

    public static LimitBreachSegmentStore newMemoryLimitBreachSegmentStore() {
        return new MemoryLimitBreachSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachSegmentStore newCachedLimitBreachSegmentStore(LimitBreachSegmentStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachSegmentStore(inner, Caches.<LimitBreachSegment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LimitBreachSegment> findLimitBreachSegments(LimitBreachSegmentStore store, LimitBreachSegmentQuery query) {
        return query.apply(store.list());
    }
}
