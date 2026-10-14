package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalContractSegmentStores {
    private SeasonalContractSegmentStores() {}

    public static SeasonalContractSegmentStore newMemorySeasonalContractSegmentStore() {
        return new MemorySeasonalContractSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalContractSegmentStore newCachedSeasonalContractSegmentStore(SeasonalContractSegmentStore inner, int ttl, Clock clock) {
        return new CachedSeasonalContractSegmentStore(
                inner,
                Caches.<SeasonalContractSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalContractSegment> findSeasonalContractSegments(SeasonalContractSegmentStore store, SeasonalContractSegmentQuery query) {
        return query.apply(store.list());
    }
}
