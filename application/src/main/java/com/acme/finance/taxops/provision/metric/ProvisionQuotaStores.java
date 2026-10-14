package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionQuotaStores {
    private ProvisionQuotaStores() {}

    public static ProvisionQuotaStore newMemoryProvisionQuotaStore() {
        return new MemoryProvisionQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionQuotaStore newCachedProvisionQuotaStore(ProvisionQuotaStore inner, int ttl, Clock clock) {
        return new CachedProvisionQuotaStore(inner, Caches.<ProvisionQuota>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ProvisionQuota> findProvisionQuotas(ProvisionQuotaStore store, ProvisionQuotaQuery query) {
        return query.apply(store.list());
    }
}
