package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyValidationDigestStores {
    private LegacyValidationDigestStores() {}

    public static LegacyValidationDigestStore newMemoryLegacyValidationDigestStore() {
        return new MemoryLegacyValidationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyValidationDigestStore newCachedLegacyValidationDigestStore(LegacyValidationDigestStore inner, int ttl, Clock clock) {
        return new CachedLegacyValidationDigestStore(
                inner,
                Caches.<LegacyValidationDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyValidationDigest> findLegacyValidationDigests(LegacyValidationDigestStore store, LegacyValidationDigestQuery query) {
        return query.apply(store.list());
    }
}
