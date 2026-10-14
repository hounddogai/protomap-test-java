package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceCheckpointStores {
    private StandalonePriceCheckpointStores() {}

    public static StandalonePriceCheckpointStore newMemoryStandalonePriceCheckpointStore() {
        return new MemoryStandalonePriceCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceCheckpointStore newCachedStandalonePriceCheckpointStore(StandalonePriceCheckpointStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceCheckpointStore(
                inner,
                Caches.<StandalonePriceCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceCheckpoint> findStandalonePriceCheckpoints(StandalonePriceCheckpointStore store, StandalonePriceCheckpointQuery query) {
        return query.apply(store.list());
    }
}
