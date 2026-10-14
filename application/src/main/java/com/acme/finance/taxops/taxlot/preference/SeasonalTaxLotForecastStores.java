package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalTaxLotForecastStores {
    private SeasonalTaxLotForecastStores() {}

    public static SeasonalTaxLotForecastStore newMemorySeasonalTaxLotForecastStore() {
        return new MemorySeasonalTaxLotForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalTaxLotForecastStore newCachedSeasonalTaxLotForecastStore(SeasonalTaxLotForecastStore inner, int ttl, Clock clock) {
        return new CachedSeasonalTaxLotForecastStore(
                inner,
                Caches.<SeasonalTaxLotForecast>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalTaxLotForecast> findSeasonalTaxLotForecasts(SeasonalTaxLotForecastStore store, SeasonalTaxLotForecastQuery query) {
        return query.apply(store.list());
    }
}
