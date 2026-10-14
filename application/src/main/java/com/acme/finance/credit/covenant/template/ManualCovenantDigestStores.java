package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCovenantDigestStores {
    private ManualCovenantDigestStores() {}

    public static ManualCovenantDigestStore newMemoryManualCovenantDigestStore() {
        return new MemoryManualCovenantDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCovenantDigestStore newCachedManualCovenantDigestStore(ManualCovenantDigestStore inner, int ttl, Clock clock) {
        return new CachedManualCovenantDigestStore(
                inner,
                Caches.<ManualCovenantDigest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualCovenantDigest> findManualCovenantDigests(ManualCovenantDigestStore store, ManualCovenantDigestQuery query) {
        return query.apply(store.list());
    }
}
