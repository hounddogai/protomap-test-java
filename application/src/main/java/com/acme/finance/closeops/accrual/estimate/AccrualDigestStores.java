package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualDigestStores {
    private AccrualDigestStores() {}

    public static AccrualDigestStore newMemoryAccrualDigestStore() {
        return new MemoryAccrualDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualDigestStore newCachedAccrualDigestStore(AccrualDigestStore inner, int ttl, Clock clock) {
        return new CachedAccrualDigestStore(inner, Caches.<AccrualDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AccrualDigest> findAccrualDigests(AccrualDigestStore store, AccrualDigestQuery query) {
        return query.apply(store.list());
    }
}
