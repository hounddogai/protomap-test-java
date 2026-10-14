package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseExceptionStores {
    private LeaseExceptionStores() {}

    public static LeaseExceptionStore newMemoryLeaseExceptionStore() {
        return new MemoryLeaseExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseExceptionStore newCachedLeaseExceptionStore(LeaseExceptionStore inner, int ttl, Clock clock) {
        return new CachedLeaseExceptionStore(inner, Caches.<LeaseException>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseException> findLeaseExceptions(LeaseExceptionStore store, LeaseExceptionQuery query) {
        return query.apply(store.list());
    }
}
