package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPurchaseCardCheckpointStores {
    private ManualPurchaseCardCheckpointStores() {}

    public static ManualPurchaseCardCheckpointStore newMemoryManualPurchaseCardCheckpointStore() {
        return new MemoryManualPurchaseCardCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPurchaseCardCheckpointStore newCachedManualPurchaseCardCheckpointStore(ManualPurchaseCardCheckpointStore inner, int ttl, Clock clock) {
        return new CachedManualPurchaseCardCheckpointStore(
                inner,
                Caches.<ManualPurchaseCardCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualPurchaseCardCheckpoint> findManualPurchaseCardCheckpoints(ManualPurchaseCardCheckpointStore store, ManualPurchaseCardCheckpointQuery query) {
        return query.apply(store.list());
    }
}
