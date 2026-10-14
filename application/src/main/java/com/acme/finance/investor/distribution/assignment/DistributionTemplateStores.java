package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionTemplateStores {
    private DistributionTemplateStores() {}

    public static DistributionTemplateStore newMemoryDistributionTemplateStore() {
        return new MemoryDistributionTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionTemplateStore newCachedDistributionTemplateStore(DistributionTemplateStore inner, int ttl, Clock clock) {
        return new CachedDistributionTemplateStore(
                inner,
                Caches.<DistributionTemplate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DistributionTemplate> findDistributionTemplates(DistributionTemplateStore store, DistributionTemplateQuery query) {
        return query.apply(store.list());
    }
}
