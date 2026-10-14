package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceSnapshotStores {
    private StandalonePriceSnapshotStores() {}

    public static StandalonePriceSnapshotStore newMemoryStandalonePriceSnapshotStore() {
        return new MemoryStandalonePriceSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceSnapshotStore newCachedStandalonePriceSnapshotStore(StandalonePriceSnapshotStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceSnapshotStore(
                inner,
                Caches.<StandalonePriceSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceSnapshot> findStandalonePriceSnapshots(StandalonePriceSnapshotStore store, StandalonePriceSnapshotQuery query) {
        return query.apply(store.list());
    }
}
