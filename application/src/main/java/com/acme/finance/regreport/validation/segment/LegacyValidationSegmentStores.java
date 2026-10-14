package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyValidationSegmentStores {
    private LegacyValidationSegmentStores() {}

    public static LegacyValidationSegmentStore newMemoryLegacyValidationSegmentStore() {
        return new MemoryLegacyValidationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyValidationSegmentStore newCachedLegacyValidationSegmentStore(LegacyValidationSegmentStore inner, int ttl, Clock clock) {
        return new CachedLegacyValidationSegmentStore(
                inner,
                Caches.<LegacyValidationSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyValidationSegment> findLegacyValidationSegments(LegacyValidationSegmentStore store, LegacyValidationSegmentQuery query) {
        return query.apply(store.list());
    }
}
