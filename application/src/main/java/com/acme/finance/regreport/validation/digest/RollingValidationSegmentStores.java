package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingValidationSegmentStores {
    private RollingValidationSegmentStores() {}

    public static RollingValidationSegmentStore newMemoryRollingValidationSegmentStore() {
        return new MemoryRollingValidationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingValidationSegmentStore newCachedRollingValidationSegmentStore(RollingValidationSegmentStore inner, int ttl, Clock clock) {
        return new CachedRollingValidationSegmentStore(
                inner,
                Caches.<RollingValidationSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingValidationSegment> findRollingValidationSegments(RollingValidationSegmentStore store, RollingValidationSegmentQuery query) {
        return query.apply(store.list());
    }
}
