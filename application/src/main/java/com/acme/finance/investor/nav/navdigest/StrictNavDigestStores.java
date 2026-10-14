package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictNavDigestStores {
    private StrictNavDigestStores() {}

    public static StrictNavDigestStore newMemoryStrictNavDigestStore() {
        return new MemoryStrictNavDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictNavDigestStore newCachedStrictNavDigestStore(StrictNavDigestStore inner, int ttl, Clock clock) {
        return new CachedStrictNavDigestStore(inner, Caches.<StrictNavDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<StrictNavDigest> findStrictNavDigests(StrictNavDigestStore store, StrictNavDigestQuery query) {
        return query.apply(store.list());
    }
}
