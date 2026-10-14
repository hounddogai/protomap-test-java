package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseQuotaStores {
    private LeaseQuotaStores() {}

    public static LeaseQuotaStore newMemoryLeaseQuotaStore() {
        return new MemoryLeaseQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseQuotaStore newCachedLeaseQuotaStore(LeaseQuotaStore inner, int ttl, Clock clock) {
        return new CachedLeaseQuotaStore(inner, Caches.<LeaseQuota>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LeaseQuota> findLeaseQuotas(LeaseQuotaStore store, LeaseQuotaQuery query) {
        return query.apply(store.list());
    }
}
