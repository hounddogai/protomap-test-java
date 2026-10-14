package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateRollupStores {
    private TemplateRollupStores() {}

    public static TemplateRollupStore newMemoryTemplateRollupStore() {
        return new MemoryTemplateRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateRollupStore newCachedTemplateRollupStore(TemplateRollupStore inner, int ttl, Clock clock) {
        return new CachedTemplateRollupStore(inner, Caches.<TemplateRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TemplateRollup> findTemplateRollups(TemplateRollupStore store, TemplateRollupQuery query) {
        return query.apply(store.list());
    }
}
