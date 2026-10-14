package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredCapitalCallDigestStores {
    private TieredCapitalCallDigestStores() {}

    public static TieredCapitalCallDigestStore newMemoryTieredCapitalCallDigestStore() {
        return new MemoryTieredCapitalCallDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredCapitalCallDigestStore newCachedTieredCapitalCallDigestStore(TieredCapitalCallDigestStore inner, int ttl, Clock clock) {
        return new CachedTieredCapitalCallDigestStore(
                inner,
                Caches.<TieredCapitalCallDigest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredCapitalCallDigest> findTieredCapitalCallDigests(TieredCapitalCallDigestStore store, TieredCapitalCallDigestQuery query) {
        return query.apply(store.list());
    }
}
