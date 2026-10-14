package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLeaseExceptionStores {
    private ManualLeaseExceptionStores() {}

    public static ManualLeaseExceptionStore newMemoryManualLeaseExceptionStore() {
        return new MemoryManualLeaseExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLeaseExceptionStore newCachedManualLeaseExceptionStore(ManualLeaseExceptionStore inner, int ttl, Clock clock) {
        return new CachedManualLeaseExceptionStore(
                inner,
                Caches.<ManualLeaseException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualLeaseException> findManualLeaseExceptions(ManualLeaseExceptionStore store, ManualLeaseExceptionQuery query) {
        return query.apply(store.list());
    }
}
