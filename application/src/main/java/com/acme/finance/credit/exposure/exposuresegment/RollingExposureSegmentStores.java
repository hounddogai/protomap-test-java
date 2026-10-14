package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingExposureSegmentStores {
    private RollingExposureSegmentStores() {}

    public static RollingExposureSegmentStore newMemoryRollingExposureSegmentStore() {
        return new MemoryRollingExposureSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingExposureSegmentStore newCachedRollingExposureSegmentStore(RollingExposureSegmentStore inner, int ttl, Clock clock) {
        return new CachedRollingExposureSegmentStore(
                inner,
                Caches.<RollingExposureSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingExposureSegment> findRollingExposureSegments(RollingExposureSegmentStore store, RollingExposureSegmentQuery query) {
        return query.apply(store.list());
    }
}
