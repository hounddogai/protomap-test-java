package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateThresholdStores {
    private TemplateThresholdStores() {}

    public static TemplateThresholdStore newMemoryTemplateThresholdStore() {
        return new MemoryTemplateThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateThresholdStore newCachedTemplateThresholdStore(TemplateThresholdStore inner, int ttl, Clock clock) {
        return new CachedTemplateThresholdStore(inner, Caches.<TemplateThreshold>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TemplateThreshold> findTemplateThresholds(TemplateThresholdStore store, TemplateThresholdQuery query) {
        return query.apply(store.list());
    }
}
