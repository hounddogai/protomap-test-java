package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictFilingCheckpointStores {
    private StrictFilingCheckpointStores() {}

    public static StrictFilingCheckpointStore newMemoryStrictFilingCheckpointStore() {
        return new MemoryStrictFilingCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictFilingCheckpointStore newCachedStrictFilingCheckpointStore(StrictFilingCheckpointStore inner, int ttl, Clock clock) {
        return new CachedStrictFilingCheckpointStore(
                inner,
                Caches.<StrictFilingCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictFilingCheckpoint> findStrictFilingCheckpoints(StrictFilingCheckpointStore store, StrictFilingCheckpointQuery query) {
        return query.apply(store.list());
    }
}
