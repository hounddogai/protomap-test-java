package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotCheckpointStores {
    private TaxLotCheckpointStores() {}

    public static TaxLotCheckpointStore newMemoryTaxLotCheckpointStore() {
        return new MemoryTaxLotCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotCheckpointStore newCachedTaxLotCheckpointStore(TaxLotCheckpointStore inner, int ttl, Clock clock) {
        return new CachedTaxLotCheckpointStore(inner, Caches.<TaxLotCheckpoint>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotCheckpoint> findTaxLotCheckpoints(TaxLotCheckpointStore store, TaxLotCheckpointQuery query) {
        return query.apply(store.list());
    }
}
