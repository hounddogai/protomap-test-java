package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultLimitBreachQuotaStores {
    private DefaultLimitBreachQuotaStores() {}

    public static DefaultLimitBreachQuotaStore newMemoryDefaultLimitBreachQuotaStore() {
        return new MemoryDefaultLimitBreachQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultLimitBreachQuotaStore newCachedDefaultLimitBreachQuotaStore(DefaultLimitBreachQuotaStore inner, int ttl, Clock clock) {
        return new CachedDefaultLimitBreachQuotaStore(
                inner,
                Caches.<DefaultLimitBreachQuota>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultLimitBreachQuota> findDefaultLimitBreachQuotas(DefaultLimitBreachQuotaStore store, DefaultLimitBreachQuotaQuery query) {
        return query.apply(store.list());
    }
}
