package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachCheckpointStores {
    private LimitBreachCheckpointStores() {}

    public static LimitBreachCheckpointStore newMemoryLimitBreachCheckpointStore() {
        return new MemoryLimitBreachCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachCheckpointStore newCachedLimitBreachCheckpointStore(LimitBreachCheckpointStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachCheckpointStore(
                inner,
                Caches.<LimitBreachCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachCheckpoint> findLimitBreachCheckpoints(LimitBreachCheckpointStore store, LimitBreachCheckpointQuery query) {
        return query.apply(store.list());
    }
}
