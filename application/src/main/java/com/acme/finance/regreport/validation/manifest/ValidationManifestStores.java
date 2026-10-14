package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationManifestStores {
    private ValidationManifestStores() {}

    public static ValidationManifestStore newMemoryValidationManifestStore() {
        return new MemoryValidationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationManifestStore newCachedValidationManifestStore(ValidationManifestStore inner, int ttl, Clock clock) {
        return new CachedValidationManifestStore(inner, Caches.<ValidationManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ValidationManifest> findValidationManifests(ValidationManifestStore store, ValidationManifestQuery query) {
        return query.apply(store.list());
    }
}
