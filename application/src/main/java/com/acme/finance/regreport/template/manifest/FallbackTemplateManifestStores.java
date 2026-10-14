package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackTemplateManifestStores {
    private FallbackTemplateManifestStores() {}

    public static FallbackTemplateManifestStore newMemoryFallbackTemplateManifestStore() {
        return new MemoryFallbackTemplateManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackTemplateManifestStore newCachedFallbackTemplateManifestStore(FallbackTemplateManifestStore inner, int ttl, Clock clock) {
        return new CachedFallbackTemplateManifestStore(
                inner,
                Caches.<FallbackTemplateManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackTemplateManifest> findFallbackTemplateManifests(FallbackTemplateManifestStore store, FallbackTemplateManifestQuery query) {
        return query.apply(store.list());
    }
}
