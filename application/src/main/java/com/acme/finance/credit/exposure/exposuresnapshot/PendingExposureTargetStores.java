package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingExposureTargetStores {
    private PendingExposureTargetStores() {}

    public static PendingExposureTargetStore newMemoryPendingExposureTargetStore() {
        return new MemoryPendingExposureTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingExposureTargetStore newCachedPendingExposureTargetStore(PendingExposureTargetStore inner, int ttl, Clock clock) {
        return new CachedPendingExposureTargetStore(
                inner,
                Caches.<PendingExposureTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingExposureTarget> findPendingExposureTargets(PendingExposureTargetStore store, PendingExposureTargetQuery query) {
        return query.apply(store.list());
    }
}
