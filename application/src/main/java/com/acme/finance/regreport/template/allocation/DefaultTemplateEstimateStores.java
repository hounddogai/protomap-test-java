package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultTemplateEstimateStores {
    private DefaultTemplateEstimateStores() {}

    public static DefaultTemplateEstimateStore newMemoryDefaultTemplateEstimateStore() {
        return new MemoryDefaultTemplateEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultTemplateEstimateStore newCachedDefaultTemplateEstimateStore(DefaultTemplateEstimateStore inner, int ttl, Clock clock) {
        return new CachedDefaultTemplateEstimateStore(
                inner,
                Caches.<DefaultTemplateEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultTemplateEstimate> findDefaultTemplateEstimates(DefaultTemplateEstimateStore store, DefaultTemplateEstimateQuery query) {
        return query.apply(store.list());
    }
}
