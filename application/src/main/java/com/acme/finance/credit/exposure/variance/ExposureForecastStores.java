package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureForecastStores {
    private ExposureForecastStores() {}

    public static ExposureForecastStore newMemoryExposureForecastStore() {
        return new MemoryExposureForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureForecastStore newCachedExposureForecastStore(ExposureForecastStore inner, int ttl, Clock clock) {
        return new CachedExposureForecastStore(inner, Caches.<ExposureForecast>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ExposureForecast> findExposureForecasts(ExposureForecastStore store, ExposureForecastQuery query) {
        return query.apply(store.list());
    }
}
