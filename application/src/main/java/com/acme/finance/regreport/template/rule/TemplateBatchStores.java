package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateBatchStores {
    private TemplateBatchStores() {}

    public static TemplateBatchStore newMemoryTemplateBatchStore() {
        return new MemoryTemplateBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateBatchStore newCachedTemplateBatchStore(TemplateBatchStore inner, int ttl, Clock clock) {
        return new CachedTemplateBatchStore(inner, Caches.<TemplateBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TemplateBatch> findTemplateBatches(TemplateBatchStore store, TemplateBatchQuery query) {
        return query.apply(store.list());
    }
}
