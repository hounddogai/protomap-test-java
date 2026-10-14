package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientAccrualDigestStores {
    private LenientAccrualDigestStores() {}

    public static LenientAccrualDigestStore newMemoryLenientAccrualDigestStore() {
        return new MemoryLenientAccrualDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientAccrualDigestStore newCachedLenientAccrualDigestStore(LenientAccrualDigestStore inner, int ttl, Clock clock) {
        return new CachedLenientAccrualDigestStore(
                inner,
                Caches.<LenientAccrualDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientAccrualDigest> findLenientAccrualDigests(LenientAccrualDigestStore store, LenientAccrualDigestQuery query) {
        return query.apply(store.list());
    }
}
