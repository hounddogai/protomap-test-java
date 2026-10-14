package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastRuleStores {
    private ForecastRuleStores() {}

    public static ForecastRuleStore newMemoryForecastRuleStore() {
        return new MemoryForecastRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastRuleStore newCachedForecastRuleStore(ForecastRuleStore inner, int ttl, Clock clock) {
        return new CachedForecastRuleStore(inner, Caches.<ForecastRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastRule> findForecastRules(ForecastRuleStore store, ForecastRuleQuery query) {
        return query.apply(store.list());
    }
}
