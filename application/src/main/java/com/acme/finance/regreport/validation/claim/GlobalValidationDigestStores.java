package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalValidationDigestStores {
    private GlobalValidationDigestStores() {}

    public static GlobalValidationDigestStore newMemoryGlobalValidationDigestStore() {
        return new MemoryGlobalValidationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalValidationDigestStore newCachedGlobalValidationDigestStore(GlobalValidationDigestStore inner, int ttl, Clock clock) {
        return new CachedGlobalValidationDigestStore(
                inner,
                Caches.<GlobalValidationDigest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalValidationDigest> findGlobalValidationDigests(GlobalValidationDigestStore store, GlobalValidationDigestQuery query) {
        return query.apply(store.list());
    }
}
