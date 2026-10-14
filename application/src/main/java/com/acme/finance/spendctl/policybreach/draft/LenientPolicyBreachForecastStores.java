package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientPolicyBreachForecastStores {
    private LenientPolicyBreachForecastStores() {}

    public static LenientPolicyBreachForecastStore newMemoryLenientPolicyBreachForecastStore() {
        return new MemoryLenientPolicyBreachForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientPolicyBreachForecastStore newCachedLenientPolicyBreachForecastStore(LenientPolicyBreachForecastStore inner, int ttl, Clock clock) {
        return new CachedLenientPolicyBreachForecastStore(
                inner,
                Caches.<LenientPolicyBreachForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientPolicyBreachForecast> findLenientPolicyBreachForecasts(LenientPolicyBreachForecastStore store, LenientPolicyBreachForecastQuery query) {
        return query.apply(store.list());
    }
}
