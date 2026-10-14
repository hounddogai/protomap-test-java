package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedExposureForecastStores {
    private CappedExposureForecastStores() {}

    public static CappedExposureForecastStore newMemoryCappedExposureForecastStore() {
        return new MemoryCappedExposureForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedExposureForecastStore newCachedCappedExposureForecastStore(CappedExposureForecastStore inner, int ttl, Clock clock) {
        return new CachedCappedExposureForecastStore(
                inner,
                Caches.<CappedExposureForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedExposureForecast> findCappedExposureForecasts(CappedExposureForecastStore store, CappedExposureForecastQuery query) {
        return query.apply(store.list());
    }
}
