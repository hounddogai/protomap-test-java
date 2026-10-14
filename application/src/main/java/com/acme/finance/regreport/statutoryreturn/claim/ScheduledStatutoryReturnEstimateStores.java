package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledStatutoryReturnEstimateStores {
    private ScheduledStatutoryReturnEstimateStores() {}

    public static ScheduledStatutoryReturnEstimateStore newMemoryScheduledStatutoryReturnEstimateStore() {
        return new MemoryScheduledStatutoryReturnEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledStatutoryReturnEstimateStore newCachedScheduledStatutoryReturnEstimateStore(ScheduledStatutoryReturnEstimateStore inner, int ttl, Clock clock) {
        return new CachedScheduledStatutoryReturnEstimateStore(
                inner,
                Caches.<ScheduledStatutoryReturnEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledStatutoryReturnEstimate> findScheduledStatutoryReturnEstimates(ScheduledStatutoryReturnEstimateStore store, ScheduledStatutoryReturnEstimateQuery query) {
        return query.apply(store.list());
    }
}
