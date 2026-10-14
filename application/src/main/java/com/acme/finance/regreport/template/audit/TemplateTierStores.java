package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateTierStores {
    private TemplateTierStores() {}

    public static TemplateTierStore newMemoryTemplateTierStore() {
        return new MemoryTemplateTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateTierStore newCachedTemplateTierStore(TemplateTierStore inner, int ttl, Clock clock) {
        return new CachedTemplateTierStore(inner, Caches.<TemplateTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TemplateTier> findTemplateTiers(TemplateTierStore store, TemplateTierQuery query) {
        return query.apply(store.list());
    }
}
