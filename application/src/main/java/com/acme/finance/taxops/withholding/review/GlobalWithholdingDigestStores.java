package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalWithholdingDigestStores {
    private GlobalWithholdingDigestStores() {}

    public static GlobalWithholdingDigestStore newMemoryGlobalWithholdingDigestStore() {
        return new MemoryGlobalWithholdingDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalWithholdingDigestStore newCachedGlobalWithholdingDigestStore(GlobalWithholdingDigestStore inner, int ttl, Clock clock) {
        return new CachedGlobalWithholdingDigestStore(
                inner,
                Caches.<GlobalWithholdingDigest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalWithholdingDigest> findGlobalWithholdingDigests(GlobalWithholdingDigestStore store, GlobalWithholdingDigestQuery query) {
        return query.apply(store.list());
    }
}
