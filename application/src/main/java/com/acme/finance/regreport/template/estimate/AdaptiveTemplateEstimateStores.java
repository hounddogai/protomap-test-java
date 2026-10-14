package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveTemplateEstimateStores {
    private AdaptiveTemplateEstimateStores() {}

    public static AdaptiveTemplateEstimateStore newMemoryAdaptiveTemplateEstimateStore() {
        return new MemoryAdaptiveTemplateEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveTemplateEstimateStore newCachedAdaptiveTemplateEstimateStore(AdaptiveTemplateEstimateStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveTemplateEstimateStore(
                inner,
                Caches.<AdaptiveTemplateEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveTemplateEstimate> findAdaptiveTemplateEstimates(AdaptiveTemplateEstimateStore store, AdaptiveTemplateEstimateQuery query) {
        return query.apply(store.list());
    }
}
