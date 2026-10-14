package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackLimitBreachCheckpointStores {
    private FallbackLimitBreachCheckpointStores() {}

    public static FallbackLimitBreachCheckpointStore newMemoryFallbackLimitBreachCheckpointStore() {
        return new MemoryFallbackLimitBreachCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackLimitBreachCheckpointStore newCachedFallbackLimitBreachCheckpointStore(FallbackLimitBreachCheckpointStore inner, int ttl, Clock clock) {
        return new CachedFallbackLimitBreachCheckpointStore(
                inner,
                Caches.<FallbackLimitBreachCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackLimitBreachCheckpoint> findFallbackLimitBreachCheckpoints(FallbackLimitBreachCheckpointStore store, FallbackLimitBreachCheckpointQuery query) {
        return query.apply(store.list());
    }
}
