package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualAccrualDigestStores {
    private ManualAccrualDigestStores() {}

    public static ManualAccrualDigestStore newMemoryManualAccrualDigestStore() {
        return new MemoryManualAccrualDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualAccrualDigestStore newCachedManualAccrualDigestStore(ManualAccrualDigestStore inner, int ttl, Clock clock) {
        return new CachedManualAccrualDigestStore(
                inner,
                Caches.<ManualAccrualDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualAccrualDigest> findManualAccrualDigests(ManualAccrualDigestStore store, ManualAccrualDigestQuery query) {
        return query.apply(store.list());
    }
}
