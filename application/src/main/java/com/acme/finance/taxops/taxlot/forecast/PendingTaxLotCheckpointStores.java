package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTaxLotCheckpointStores {
    private PendingTaxLotCheckpointStores() {}

    public static PendingTaxLotCheckpointStore newMemoryPendingTaxLotCheckpointStore() {
        return new MemoryPendingTaxLotCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTaxLotCheckpointStore newCachedPendingTaxLotCheckpointStore(PendingTaxLotCheckpointStore inner, int ttl, Clock clock) {
        return new CachedPendingTaxLotCheckpointStore(
                inner,
                Caches.<PendingTaxLotCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingTaxLotCheckpoint> findPendingTaxLotCheckpoints(PendingTaxLotCheckpointStore store, PendingTaxLotCheckpointQuery query) {
        return query.apply(store.list());
    }
}
