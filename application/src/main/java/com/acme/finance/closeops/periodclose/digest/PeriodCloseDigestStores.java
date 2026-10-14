package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseDigestStores {
    private PeriodCloseDigestStores() {}

    public static PeriodCloseDigestStore newMemoryPeriodCloseDigestStore() {
        return new MemoryPeriodCloseDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseDigestStore newCachedPeriodCloseDigestStore(PeriodCloseDigestStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseDigestStore(inner, Caches.<PeriodCloseDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseDigest> findPeriodCloseDigests(PeriodCloseDigestStore store, PeriodCloseDigestQuery query) {
        return query.apply(store.list());
    }
}
