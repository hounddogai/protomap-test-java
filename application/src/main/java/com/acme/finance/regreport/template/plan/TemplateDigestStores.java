package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateDigestStores {
    private TemplateDigestStores() {}

    public static TemplateDigestStore newMemoryTemplateDigestStore() {
        return new MemoryTemplateDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateDigestStore newCachedTemplateDigestStore(TemplateDigestStore inner, int ttl, Clock clock) {
        return new CachedTemplateDigestStore(inner, Caches.<TemplateDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateDigest> findTemplateDigests(TemplateDigestStore store, TemplateDigestQuery query) {
        return query.apply(store.list());
    }
}
