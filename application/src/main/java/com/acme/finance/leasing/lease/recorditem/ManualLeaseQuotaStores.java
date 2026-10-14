package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLeaseQuotaStores {
    private ManualLeaseQuotaStores() {}

    public static ManualLeaseQuotaStore newMemoryManualLeaseQuotaStore() {
        return new MemoryManualLeaseQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLeaseQuotaStore newCachedManualLeaseQuotaStore(ManualLeaseQuotaStore inner, int ttl, Clock clock) {
        return new CachedManualLeaseQuotaStore(inner, Caches.<ManualLeaseQuota>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ManualLeaseQuota> findManualLeaseQuotas(ManualLeaseQuotaStore store, ManualLeaseQuotaQuery query) {
        return query.apply(store.list());
    }
}
