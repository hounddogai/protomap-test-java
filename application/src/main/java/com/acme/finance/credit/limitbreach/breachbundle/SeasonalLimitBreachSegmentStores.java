package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalLimitBreachSegmentStores {
    private SeasonalLimitBreachSegmentStores() {}

    public static SeasonalLimitBreachSegmentStore newMemorySeasonalLimitBreachSegmentStore() {
        return new MemorySeasonalLimitBreachSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalLimitBreachSegmentStore newCachedSeasonalLimitBreachSegmentStore(SeasonalLimitBreachSegmentStore inner, int ttl, Clock clock) {
        return new CachedSeasonalLimitBreachSegmentStore(
                inner,
                Caches.<SeasonalLimitBreachSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalLimitBreachSegment> findSeasonalLimitBreachSegments(SeasonalLimitBreachSegmentStore store, SeasonalLimitBreachSegmentQuery query) {
        return query.apply(store.list());
    }
}
