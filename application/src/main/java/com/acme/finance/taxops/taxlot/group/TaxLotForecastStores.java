package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotForecastStores {
    private TaxLotForecastStores() {}

    public static TaxLotForecastStore newMemoryTaxLotForecastStore() {
        return new MemoryTaxLotForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotForecastStore newCachedTaxLotForecastStore(TaxLotForecastStore inner, int ttl, Clock clock) {
        return new CachedTaxLotForecastStore(inner, Caches.<TaxLotForecast>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TaxLotForecast> findTaxLotForecasts(TaxLotForecastStore store, TaxLotForecastQuery query) {
        return query.apply(store.list());
    }
}
