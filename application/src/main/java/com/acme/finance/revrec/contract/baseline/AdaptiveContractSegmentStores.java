package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveContractSegmentStores {
    private AdaptiveContractSegmentStores() {}

    public static AdaptiveContractSegmentStore newMemoryAdaptiveContractSegmentStore() {
        return new MemoryAdaptiveContractSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveContractSegmentStore newCachedAdaptiveContractSegmentStore(AdaptiveContractSegmentStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveContractSegmentStore(
                inner,
                Caches.<AdaptiveContractSegment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveContractSegment> findAdaptiveContractSegments(AdaptiveContractSegmentStore store, AdaptiveContractSegmentQuery query) {
        return query.apply(store.list());
    }
}
