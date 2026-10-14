package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardCheckpointStores {
    private PurchaseCardCheckpointStores() {}

    public static PurchaseCardCheckpointStore newMemoryPurchaseCardCheckpointStore() {
        return new MemoryPurchaseCardCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardCheckpointStore newCachedPurchaseCardCheckpointStore(PurchaseCardCheckpointStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardCheckpointStore(
                inner,
                Caches.<PurchaseCardCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardCheckpoint> findPurchaseCardCheckpoints(PurchaseCardCheckpointStore store, PurchaseCardCheckpointQuery query) {
        return query.apply(store.list());
    }
}
