package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingForecastStores {
    private BillingForecastStores() {}

    public static BillingForecastStore newMemoryBillingForecastStore() {
        return new MemoryBillingForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingForecastStore newCachedBillingForecastStore(BillingForecastStore inner, int ttl, Clock clock) {
        return new CachedBillingForecastStore(inner, Caches.<BillingForecast>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BillingForecast> findBillingForecasts(BillingForecastStore store, BillingForecastQuery query) {
        return query.apply(store.list());
    }
}
