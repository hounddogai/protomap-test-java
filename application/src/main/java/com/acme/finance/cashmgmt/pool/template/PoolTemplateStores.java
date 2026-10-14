package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolTemplateStores {
    private PoolTemplateStores() {}

    public static PoolTemplateStore newMemoryPoolTemplateStore() {
        return new MemoryPoolTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolTemplateStore newCachedPoolTemplateStore(PoolTemplateStore inner, int ttl, Clock clock) {
        return new CachedPoolTemplateStore(inner, Caches.<PoolTemplate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PoolTemplate> findPoolTemplates(PoolTemplateStore store, PoolTemplateQuery query) {
        return query.apply(store.list());
    }
}
