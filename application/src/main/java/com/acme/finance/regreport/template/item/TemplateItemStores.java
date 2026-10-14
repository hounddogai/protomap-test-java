package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateItemStores {
    private TemplateItemStores() {}

    public static TemplateItemStore newMemoryTemplateItemStore() {
        return new MemoryTemplateItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateItemStore newCachedTemplateItemStore(TemplateItemStore inner, int ttl, Clock clock) {
        return new CachedTemplateItemStore(inner, Caches.<TemplateItem>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateItem> findTemplateItems(TemplateItemStore store, TemplateItemQuery query) {
        return query.apply(store.list());
    }
}
