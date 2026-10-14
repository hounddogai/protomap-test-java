package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateExceptionStores {
    private TemplateExceptionStores() {}

    public static TemplateExceptionStore newMemoryTemplateExceptionStore() {
        return new MemoryTemplateExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateExceptionStore newCachedTemplateExceptionStore(TemplateExceptionStore inner, int ttl, Clock clock) {
        return new CachedTemplateExceptionStore(inner, Caches.<TemplateException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateException> findTemplateExceptions(TemplateExceptionStore store, TemplateExceptionQuery query) {
        return query.apply(store.list());
    }
}
