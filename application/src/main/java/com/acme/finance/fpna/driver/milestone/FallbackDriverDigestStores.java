package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDriverDigestStores {
    private FallbackDriverDigestStores() {}

    public static FallbackDriverDigestStore newMemoryFallbackDriverDigestStore() {
        return new MemoryFallbackDriverDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDriverDigestStore newCachedFallbackDriverDigestStore(FallbackDriverDigestStore inner, int ttl, Clock clock) {
        return new CachedFallbackDriverDigestStore(
                inner,
                Caches.<FallbackDriverDigest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDriverDigest> findFallbackDriverDigests(FallbackDriverDigestStore store, FallbackDriverDigestQuery query) {
        return query.apply(store.list());
    }
}
