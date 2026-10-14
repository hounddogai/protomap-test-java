package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalScheduleCheckpointStores {
    private RegionalScheduleCheckpointStores() {}

    public static RegionalScheduleCheckpointStore newMemoryRegionalScheduleCheckpointStore() {
        return new MemoryRegionalScheduleCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalScheduleCheckpointStore newCachedRegionalScheduleCheckpointStore(RegionalScheduleCheckpointStore inner, int ttl, Clock clock) {
        return new CachedRegionalScheduleCheckpointStore(
                inner,
                Caches.<RegionalScheduleCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalScheduleCheckpoint> findRegionalScheduleCheckpoints(RegionalScheduleCheckpointStore store, RegionalScheduleCheckpointQuery query) {
        return query.apply(store.list());
    }
}
