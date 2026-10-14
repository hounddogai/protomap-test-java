package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackScenarioTemplateStores {
    private FallbackScenarioTemplateStores() {}

    public static FallbackScenarioTemplateStore newMemoryFallbackScenarioTemplateStore() {
        return new MemoryFallbackScenarioTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackScenarioTemplateStore newCachedFallbackScenarioTemplateStore(FallbackScenarioTemplateStore inner, int ttl, Clock clock) {
        return new CachedFallbackScenarioTemplateStore(
                inner,
                Caches.<FallbackScenarioTemplate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackScenarioTemplate> findFallbackScenarioTemplates(FallbackScenarioTemplateStore store, FallbackScenarioTemplateQuery query) {
        return query.apply(store.list());
    }
}
