package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalQuotaStores {
    private RenewalQuotaStores() {}

    public static RenewalQuotaStore newMemoryRenewalQuotaStore() {
        return new MemoryRenewalQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalQuotaStore newCachedRenewalQuotaStore(RenewalQuotaStore inner, int ttl, Clock clock) {
        return new CachedRenewalQuotaStore(inner, Caches.<RenewalQuota>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalQuota> findRenewalQuotas(RenewalQuotaStore store, RenewalQuotaQuery query) {
        return query.apply(store.list());
    }
}
