package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachForecastStores {
    private PolicyBreachForecastStores() {}

    public static PolicyBreachForecastStore newMemoryPolicyBreachForecastStore() {
        return new MemoryPolicyBreachForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachForecastStore newCachedPolicyBreachForecastStore(PolicyBreachForecastStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachForecastStore(
                inner,
                Caches.<PolicyBreachForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachForecast> findPolicyBreachForecasts(PolicyBreachForecastStore store, PolicyBreachForecastQuery query) {
        return query.apply(store.list());
    }
}
