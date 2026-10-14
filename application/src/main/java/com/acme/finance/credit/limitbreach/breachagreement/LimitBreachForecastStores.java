package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachForecastStores {
    private LimitBreachForecastStores() {}

    public static LimitBreachForecastStore newMemoryLimitBreachForecastStore() {
        return new MemoryLimitBreachForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachForecastStore newCachedLimitBreachForecastStore(LimitBreachForecastStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachForecastStore(
                inner,
                Caches.<LimitBreachForecast>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachForecast> findLimitBreachForecasts(LimitBreachForecastStore store, LimitBreachForecastQuery query) {
        return query.apply(store.list());
    }
}
