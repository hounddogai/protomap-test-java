package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackWithholdingDigestStores {
    private FallbackWithholdingDigestStores() {}

    public static FallbackWithholdingDigestStore newMemoryFallbackWithholdingDigestStore() {
        return new MemoryFallbackWithholdingDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackWithholdingDigestStore newCachedFallbackWithholdingDigestStore(FallbackWithholdingDigestStore inner, int ttl, Clock clock) {
        return new CachedFallbackWithholdingDigestStore(
                inner,
                Caches.<FallbackWithholdingDigest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackWithholdingDigest> findFallbackWithholdingDigests(FallbackWithholdingDigestStore store, FallbackWithholdingDigestQuery query) {
        return query.apply(store.list());
    }
}
