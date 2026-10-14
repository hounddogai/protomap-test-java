package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateCycleStores {
    private TemplateCycleStores() {}

    public static TemplateCycleStore newMemoryTemplateCycleStore() {
        return new MemoryTemplateCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateCycleStore newCachedTemplateCycleStore(TemplateCycleStore inner, int ttl, Clock clock) {
        return new CachedTemplateCycleStore(inner, Caches.<TemplateCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TemplateCycle> findTemplateCycles(TemplateCycleStore store, TemplateCycleQuery query) {
        return query.apply(store.list());
    }
}
