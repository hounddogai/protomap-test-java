package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualStatutoryReturnEstimateStores {
    private ManualStatutoryReturnEstimateStores() {}

    public static ManualStatutoryReturnEstimateStore newMemoryManualStatutoryReturnEstimateStore() {
        return new MemoryManualStatutoryReturnEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualStatutoryReturnEstimateStore newCachedManualStatutoryReturnEstimateStore(ManualStatutoryReturnEstimateStore inner, int ttl, Clock clock) {
        return new CachedManualStatutoryReturnEstimateStore(
                inner,
                Caches.<ManualStatutoryReturnEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualStatutoryReturnEstimate> findManualStatutoryReturnEstimates(ManualStatutoryReturnEstimateStore store, ManualStatutoryReturnEstimateQuery query) {
        return query.apply(store.list());
    }
}
