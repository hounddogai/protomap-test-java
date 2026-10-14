package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavTemplateStores {
    private NavTemplateStores() {}

    public static NavTemplateStore newMemoryNavTemplateStore() {
        return new MemoryNavTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavTemplateStore newCachedNavTemplateStore(NavTemplateStore inner, int ttl, Clock clock) {
        return new CachedNavTemplateStore(inner, Caches.<NavTemplate>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NavTemplate> findNavTemplates(NavTemplateStore store, NavTemplateQuery query) {
        return query.apply(store.list());
    }
}
