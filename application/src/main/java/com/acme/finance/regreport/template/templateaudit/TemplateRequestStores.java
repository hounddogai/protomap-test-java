package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateRequestStores {
    private TemplateRequestStores() {}

    public static TemplateRequestStore newMemoryTemplateRequestStore() {
        return new MemoryTemplateRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateRequestStore newCachedTemplateRequestStore(TemplateRequestStore inner, int ttl, Clock clock) {
        return new CachedTemplateRequestStore(inner, Caches.<TemplateRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateRequest> findTemplateRequests(TemplateRequestStore store, TemplateRequestQuery query) {
        return query.apply(store.list());
    }
}
