package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastCheckpointStores {
    private ForecastCheckpointStores() {}

    public static ForecastCheckpointStore newMemoryForecastCheckpointStore() {
        return new MemoryForecastCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastCheckpointStore newCachedForecastCheckpointStore(ForecastCheckpointStore inner, int ttl, Clock clock) {
        return new CachedForecastCheckpointStore(inner, Caches.<ForecastCheckpoint>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ForecastCheckpoint> findForecastCheckpoints(ForecastCheckpointStore store, ForecastCheckpointQuery query) {
        return query.apply(store.list());
    }
}
