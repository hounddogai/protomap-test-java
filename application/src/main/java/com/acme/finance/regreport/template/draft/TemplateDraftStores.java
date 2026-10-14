package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateDraftStores {
    private TemplateDraftStores() {}

    public static TemplateDraftStore newMemoryTemplateDraftStore() {
        return new MemoryTemplateDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateDraftStore newCachedTemplateDraftStore(TemplateDraftStore inner, int ttl, Clock clock) {
        return new CachedTemplateDraftStore(inner, Caches.<TemplateDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TemplateDraft> findTemplateDrafts(TemplateDraftStore store, TemplateDraftQuery query) {
        return query.apply(store.list());
    }
}
