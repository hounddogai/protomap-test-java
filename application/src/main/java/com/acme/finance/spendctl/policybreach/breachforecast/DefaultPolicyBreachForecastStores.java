package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultPolicyBreachForecastStores {
    private DefaultPolicyBreachForecastStores() {}

    public static DefaultPolicyBreachForecastStore newMemoryDefaultPolicyBreachForecastStore() {
        return new MemoryDefaultPolicyBreachForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultPolicyBreachForecastStore newCachedDefaultPolicyBreachForecastStore(DefaultPolicyBreachForecastStore inner, int ttl, Clock clock) {
        return new CachedDefaultPolicyBreachForecastStore(
                inner,
                Caches.<DefaultPolicyBreachForecast>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultPolicyBreachForecast> findDefaultPolicyBreachForecasts(DefaultPolicyBreachForecastStore store, DefaultPolicyBreachForecastQuery query) {
        return query.apply(store.list());
    }
}
