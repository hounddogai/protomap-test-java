package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantTemplateStores {
    private CovenantTemplateStores() {}

    public static CovenantTemplateStore newMemoryCovenantTemplateStore() {
        return new MemoryCovenantTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantTemplateStore newCachedCovenantTemplateStore(CovenantTemplateStore inner, int ttl, Clock clock) {
        return new CachedCovenantTemplateStore(inner, Caches.<CovenantTemplate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CovenantTemplate> findCovenantTemplates(CovenantTemplateStore store, CovenantTemplateQuery query) {
        return query.apply(store.list());
    }
}
