package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingExposureRollupStores {
    private PendingExposureRollupStores() {}

    public static PendingExposureRollupStore newMemoryPendingExposureRollupStore() {
        return new MemoryPendingExposureRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingExposureRollupStore newCachedPendingExposureRollupStore(PendingExposureRollupStore inner, int ttl, Clock clock) {
        return new CachedPendingExposureRollupStore(
                inner,
                Caches.<PendingExposureRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingExposureRollup> findPendingExposureRollups(PendingExposureRollupStore store, PendingExposureRollupQuery query) {
        return query.apply(store.list());
    }
}
