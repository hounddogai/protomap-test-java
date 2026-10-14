package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPurchaseCardMetricStores {
    private GlobalPurchaseCardMetricStores() {}

    public static GlobalPurchaseCardMetricStore newMemoryGlobalPurchaseCardMetricStore() {
        return new MemoryGlobalPurchaseCardMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPurchaseCardMetricStore newCachedGlobalPurchaseCardMetricStore(GlobalPurchaseCardMetricStore inner, int ttl, Clock clock) {
        return new CachedGlobalPurchaseCardMetricStore(
                inner,
                Caches.<GlobalPurchaseCardMetric>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPurchaseCardMetric> findGlobalPurchaseCardMetrics(GlobalPurchaseCardMetricStore store, GlobalPurchaseCardMetricQuery query) {
        return query.apply(store.list());
    }
}
