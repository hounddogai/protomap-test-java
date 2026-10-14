package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryNexusQuotaStores {
    private PrimaryNexusQuotaStores() {}

    public static PrimaryNexusQuotaStore newMemoryPrimaryNexusQuotaStore() {
        return new MemoryPrimaryNexusQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryNexusQuotaStore newCachedPrimaryNexusQuotaStore(PrimaryNexusQuotaStore inner, int ttl, Clock clock) {
        return new CachedPrimaryNexusQuotaStore(inner, Caches.<PrimaryNexusQuota>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PrimaryNexusQuota> findPrimaryNexusQuotas(PrimaryNexusQuotaStore store, PrimaryNexusQuotaQuery query) {
        return query.apply(store.list());
    }
}
