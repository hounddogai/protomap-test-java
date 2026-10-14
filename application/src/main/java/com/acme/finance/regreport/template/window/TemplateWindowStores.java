package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateWindowStores {
    private TemplateWindowStores() {}

    public static TemplateWindowStore newMemoryTemplateWindowStore() {
        return new MemoryTemplateWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateWindowStore newCachedTemplateWindowStore(TemplateWindowStore inner, int ttl, Clock clock) {
        return new CachedTemplateWindowStore(inner, Caches.<TemplateWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TemplateWindow> findTemplateWindows(TemplateWindowStore store, TemplateWindowQuery query) {
        return query.apply(store.list());
    }
}
