package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseRequestStores {
    private LeaseRequestStores() {}

    public static LeaseRequestStore newMemoryLeaseRequestStore() {
        return new MemoryLeaseRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseRequestStore newCachedLeaseRequestStore(LeaseRequestStore inner, int ttl, Clock clock) {
        return new CachedLeaseRequestStore(inner, Caches.<LeaseRequest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseRequest> findLeaseRequests(LeaseRequestStore store, LeaseRequestQuery query) {
        return query.apply(store.list());
    }
}
