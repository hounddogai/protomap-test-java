package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledFilingCheckpointStores {
    private ScheduledFilingCheckpointStores() {}

    public static ScheduledFilingCheckpointStore newMemoryScheduledFilingCheckpointStore() {
        return new MemoryScheduledFilingCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledFilingCheckpointStore newCachedScheduledFilingCheckpointStore(ScheduledFilingCheckpointStore inner, int ttl, Clock clock) {
        return new CachedScheduledFilingCheckpointStore(
                inner,
                Caches.<ScheduledFilingCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledFilingCheckpoint> findScheduledFilingCheckpoints(ScheduledFilingCheckpointStore store, ScheduledFilingCheckpointQuery query) {
        return query.apply(store.list());
    }
}
