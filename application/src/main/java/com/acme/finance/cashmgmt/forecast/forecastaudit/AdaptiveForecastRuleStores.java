package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveForecastRuleStores {
    private AdaptiveForecastRuleStores() {}

    public static AdaptiveForecastRuleStore newMemoryAdaptiveForecastRuleStore() {
        return new MemoryAdaptiveForecastRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveForecastRuleStore newCachedAdaptiveForecastRuleStore(AdaptiveForecastRuleStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveForecastRuleStore(
                inner,
                Caches.<AdaptiveForecastRule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveForecastRule> findAdaptiveForecastRules(AdaptiveForecastRuleStore store, AdaptiveForecastRuleQuery query) {
        return query.apply(store.list());
    }
}
