package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackRemeasurementTemplateStores {
    private FallbackRemeasurementTemplateStores() {}

    public static FallbackRemeasurementTemplateStore newMemoryFallbackRemeasurementTemplateStore() {
        return new MemoryFallbackRemeasurementTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackRemeasurementTemplateStore newCachedFallbackRemeasurementTemplateStore(FallbackRemeasurementTemplateStore inner, int ttl, Clock clock) {
        return new CachedFallbackRemeasurementTemplateStore(
                inner,
                Caches.<FallbackRemeasurementTemplate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackRemeasurementTemplate> findFallbackRemeasurementTemplates(FallbackRemeasurementTemplateStore store, FallbackRemeasurementTemplateQuery query) {
        return query.apply(store.list());
    }
}
