package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedPurchaseCardMetricStores {
    private CappedPurchaseCardMetricStores() {}

    public static CappedPurchaseCardMetricStore newMemoryCappedPurchaseCardMetricStore() {
        return new MemoryCappedPurchaseCardMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedPurchaseCardMetricStore newCachedCappedPurchaseCardMetricStore(CappedPurchaseCardMetricStore inner, int ttl, Clock clock) {
        return new CachedCappedPurchaseCardMetricStore(
                inner,
                Caches.<CappedPurchaseCardMetric>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedPurchaseCardMetric> findCappedPurchaseCardMetrics(CappedPurchaseCardMetricStore store, CappedPurchaseCardMetricQuery query) {
        return query.apply(store.list());
    }
}
