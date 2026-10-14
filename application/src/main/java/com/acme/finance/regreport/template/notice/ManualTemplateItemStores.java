package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualTemplateItemStores {
    private ManualTemplateItemStores() {}

    public static ManualTemplateItemStore newMemoryManualTemplateItemStore() {
        return new MemoryManualTemplateItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualTemplateItemStore newCachedManualTemplateItemStore(ManualTemplateItemStore inner, int ttl, Clock clock) {
        return new CachedManualTemplateItemStore(inner, Caches.<ManualTemplateItem>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ManualTemplateItem> findManualTemplateItems(ManualTemplateItemStore store, ManualTemplateItemQuery query) {
        return query.apply(store.list());
    }
}
