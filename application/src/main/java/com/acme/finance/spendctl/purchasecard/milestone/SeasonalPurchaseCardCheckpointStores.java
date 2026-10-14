package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPurchaseCardCheckpointStores {
    private SeasonalPurchaseCardCheckpointStores() {}

    public static SeasonalPurchaseCardCheckpointStore newMemorySeasonalPurchaseCardCheckpointStore() {
        return new MemorySeasonalPurchaseCardCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPurchaseCardCheckpointStore newCachedSeasonalPurchaseCardCheckpointStore(SeasonalPurchaseCardCheckpointStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPurchaseCardCheckpointStore(
                inner,
                Caches.<SeasonalPurchaseCardCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPurchaseCardCheckpoint> findSeasonalPurchaseCardCheckpoints(SeasonalPurchaseCardCheckpointStore store, SeasonalPurchaseCardCheckpointQuery query) {
        return query.apply(store.list());
    }
}
