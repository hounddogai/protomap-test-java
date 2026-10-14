package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedExposureTemplateStores {
    private WeightedExposureTemplateStores() {}

    public static WeightedExposureTemplateStore newMemoryWeightedExposureTemplateStore() {
        return new MemoryWeightedExposureTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedExposureTemplateStore newCachedWeightedExposureTemplateStore(WeightedExposureTemplateStore inner, int ttl, Clock clock) {
        return new CachedWeightedExposureTemplateStore(
                inner,
                Caches.<WeightedExposureTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedExposureTemplate> findWeightedExposureTemplates(WeightedExposureTemplateStore store, WeightedExposureTemplateQuery query) {
        return query.apply(store.list());
    }
}
