package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPolicyBreachForecastStores {
    private SeasonalPolicyBreachForecastStores() {}

    public static SeasonalPolicyBreachForecastStore newMemorySeasonalPolicyBreachForecastStore() {
        return new MemorySeasonalPolicyBreachForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPolicyBreachForecastStore newCachedSeasonalPolicyBreachForecastStore(SeasonalPolicyBreachForecastStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPolicyBreachForecastStore(
                inner,
                Caches.<SeasonalPolicyBreachForecast>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPolicyBreachForecast> findSeasonalPolicyBreachForecasts(SeasonalPolicyBreachForecastStore store, SeasonalPolicyBreachForecastQuery query) {
        return query.apply(store.list());
    }
}
