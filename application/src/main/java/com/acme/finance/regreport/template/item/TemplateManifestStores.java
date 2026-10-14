package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateManifestStores {
    private TemplateManifestStores() {}

    public static TemplateManifestStore newMemoryTemplateManifestStore() {
        return new MemoryTemplateManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateManifestStore newCachedTemplateManifestStore(TemplateManifestStore inner, int ttl, Clock clock) {
        return new CachedTemplateManifestStore(inner, Caches.<TemplateManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TemplateManifest> findTemplateManifests(TemplateManifestStore store, TemplateManifestQuery query) {
        return query.apply(store.list());
    }
}
