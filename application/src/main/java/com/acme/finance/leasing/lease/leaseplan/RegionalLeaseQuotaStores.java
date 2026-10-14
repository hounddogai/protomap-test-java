package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalLeaseQuotaStores {
    private RegionalLeaseQuotaStores() {}

    public static RegionalLeaseQuotaStore newMemoryRegionalLeaseQuotaStore() {
        return new MemoryRegionalLeaseQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalLeaseQuotaStore newCachedRegionalLeaseQuotaStore(RegionalLeaseQuotaStore inner, int ttl, Clock clock) {
        return new CachedRegionalLeaseQuotaStore(inner, Caches.<RegionalLeaseQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RegionalLeaseQuota> findRegionalLeaseQuotas(RegionalLeaseQuotaStore store, RegionalLeaseQuotaQuery query) {
        return query.apply(store.list());
    }
}
