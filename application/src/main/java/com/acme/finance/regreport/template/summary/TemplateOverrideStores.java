package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateOverrideStores {
    private TemplateOverrideStores() {}

    public static TemplateOverrideStore newMemoryTemplateOverrideStore() {
        return new MemoryTemplateOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateOverrideStore newCachedTemplateOverrideStore(TemplateOverrideStore inner, int ttl, Clock clock) {
        return new CachedTemplateOverrideStore(inner, Caches.<TemplateOverride>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TemplateOverride> findTemplateOverrides(TemplateOverrideStore store, TemplateOverrideQuery query) {
        return query.apply(store.list());
    }
}
