package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateTargetStores {
    private TemplateTargetStores() {}

    public static TemplateTargetStore newMemoryTemplateTargetStore() {
        return new MemoryTemplateTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateTargetStore newCachedTemplateTargetStore(TemplateTargetStore inner, int ttl, Clock clock) {
        return new CachedTemplateTargetStore(inner, Caches.<TemplateTarget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateTarget> findTemplateTargets(TemplateTargetStore store, TemplateTargetQuery query) {
        return query.apply(store.list());
    }
}
