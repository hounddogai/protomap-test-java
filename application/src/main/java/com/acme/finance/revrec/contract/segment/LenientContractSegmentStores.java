package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientContractSegmentStores {
    private LenientContractSegmentStores() {}

    public static LenientContractSegmentStore newMemoryLenientContractSegmentStore() {
        return new MemoryLenientContractSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientContractSegmentStore newCachedLenientContractSegmentStore(LenientContractSegmentStore inner, int ttl, Clock clock) {
        return new CachedLenientContractSegmentStore(
                inner,
                Caches.<LenientContractSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientContractSegment> findLenientContractSegments(LenientContractSegmentStore store, LenientContractSegmentQuery query) {
        return query.apply(store.list());
    }
}
