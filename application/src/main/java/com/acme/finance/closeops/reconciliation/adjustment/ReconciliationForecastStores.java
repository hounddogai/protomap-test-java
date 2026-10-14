package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationForecastStores {
    private ReconciliationForecastStores() {}

    public static ReconciliationForecastStore newMemoryReconciliationForecastStore() {
        return new MemoryReconciliationForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationForecastStore newCachedReconciliationForecastStore(ReconciliationForecastStore inner, int ttl, Clock clock) {
        return new CachedReconciliationForecastStore(
                inner,
                Caches.<ReconciliationForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationForecast> findReconciliationForecasts(ReconciliationForecastStore store, ReconciliationForecastQuery query) {
        return query.apply(store.list());
    }
}
