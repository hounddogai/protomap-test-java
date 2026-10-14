package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioForecastStores {
    private ScenarioForecastStores() {}

    public static ScenarioForecastStore newMemoryScenarioForecastStore() {
        return new MemoryScenarioForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioForecastStore newCachedScenarioForecastStore(ScenarioForecastStore inner, int ttl, Clock clock) {
        return new CachedScenarioForecastStore(inner, Caches.<ScenarioForecast>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScenarioForecast> findScenarioForecasts(ScenarioForecastStore store, ScenarioForecastQuery query) {
        return query.apply(store.list());
    }
}
