package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateEntryStores {
    private TemplateEntryStores() {}

    public static TemplateEntryStore newMemoryTemplateEntryStore() {
        return new MemoryTemplateEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateEntryStore newCachedTemplateEntryStore(TemplateEntryStore inner, int ttl, Clock clock) {
        return new CachedTemplateEntryStore(inner, Caches.<TemplateEntry>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TemplateEntry> findTemplateEntries(TemplateEntryStore store, TemplateEntryQuery query) {
        return query.apply(store.list());
    }
}
