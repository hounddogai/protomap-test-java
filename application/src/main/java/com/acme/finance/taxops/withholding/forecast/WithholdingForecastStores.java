package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingForecastStores {
    private WithholdingForecastStores() {}

    public static WithholdingForecastStore newMemoryWithholdingForecastStore() {
        return new MemoryWithholdingForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingForecastStore newCachedWithholdingForecastStore(WithholdingForecastStore inner, int ttl, Clock clock) {
        return new CachedWithholdingForecastStore(
                inner,
                Caches.<WithholdingForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingForecast> findWithholdingForecasts(WithholdingForecastStore store, WithholdingForecastQuery query) {
        return query.apply(store.list());
    }
}
