package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackNavTemplateStores {
    private FallbackNavTemplateStores() {}

    public static FallbackNavTemplateStore newMemoryFallbackNavTemplateStore() {
        return new MemoryFallbackNavTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackNavTemplateStore newCachedFallbackNavTemplateStore(FallbackNavTemplateStore inner, int ttl, Clock clock) {
        return new CachedFallbackNavTemplateStore(inner, Caches.<FallbackNavTemplate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FallbackNavTemplate> findFallbackNavTemplates(FallbackNavTemplateStore store, FallbackNavTemplateQuery query) {
        return query.apply(store.list());
    }
}
