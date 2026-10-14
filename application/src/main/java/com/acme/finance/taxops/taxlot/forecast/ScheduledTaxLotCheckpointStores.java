package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledTaxLotCheckpointStores {
    private ScheduledTaxLotCheckpointStores() {}

    public static ScheduledTaxLotCheckpointStore newMemoryScheduledTaxLotCheckpointStore() {
        return new MemoryScheduledTaxLotCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledTaxLotCheckpointStore newCachedScheduledTaxLotCheckpointStore(ScheduledTaxLotCheckpointStore inner, int ttl, Clock clock) {
        return new CachedScheduledTaxLotCheckpointStore(
                inner,
                Caches.<ScheduledTaxLotCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledTaxLotCheckpoint> findScheduledTaxLotCheckpoints(ScheduledTaxLotCheckpointStore store, ScheduledTaxLotCheckpointQuery query) {
        return query.apply(store.list());
    }
}
