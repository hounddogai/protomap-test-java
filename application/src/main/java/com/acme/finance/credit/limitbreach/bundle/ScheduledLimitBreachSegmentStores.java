package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledLimitBreachSegmentStores {
    private ScheduledLimitBreachSegmentStores() {}

    public static ScheduledLimitBreachSegmentStore newMemoryScheduledLimitBreachSegmentStore() {
        return new MemoryScheduledLimitBreachSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledLimitBreachSegmentStore newCachedScheduledLimitBreachSegmentStore(ScheduledLimitBreachSegmentStore inner, int ttl, Clock clock) {
        return new CachedScheduledLimitBreachSegmentStore(
                inner,
                Caches.<ScheduledLimitBreachSegment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledLimitBreachSegment> findScheduledLimitBreachSegments(ScheduledLimitBreachSegmentStore store, ScheduledLimitBreachSegmentQuery query) {
        return query.apply(store.list());
    }
}
