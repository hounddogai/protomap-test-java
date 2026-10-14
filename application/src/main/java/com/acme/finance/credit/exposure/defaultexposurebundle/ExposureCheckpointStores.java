package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureCheckpointStores {
    private ExposureCheckpointStores() {}

    public static ExposureCheckpointStore newMemoryExposureCheckpointStore() {
        return new MemoryExposureCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureCheckpointStore newCachedExposureCheckpointStore(ExposureCheckpointStore inner, int ttl, Clock clock) {
        return new CachedExposureCheckpointStore(inner, Caches.<ExposureCheckpoint>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ExposureCheckpoint> findExposureCheckpoints(ExposureCheckpointStore store, ExposureCheckpointQuery query) {
        return query.apply(store.list());
    }
}
