package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallQuotaStores {
    private CapitalCallQuotaStores() {}

    public static CapitalCallQuotaStore newMemoryCapitalCallQuotaStore() {
        return new MemoryCapitalCallQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallQuotaStore newCachedCapitalCallQuotaStore(CapitalCallQuotaStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallQuotaStore(inner, Caches.<CapitalCallQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CapitalCallQuota> findCapitalCallQuotas(CapitalCallQuotaStore store, CapitalCallQuotaQuery query) {
        return query.apply(store.list());
    }
}
