package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachQuotaStores {
    private LimitBreachQuotaStores() {}

    public static LimitBreachQuotaStore newMemoryLimitBreachQuotaStore() {
        return new MemoryLimitBreachQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachQuotaStore newCachedLimitBreachQuotaStore(LimitBreachQuotaStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachQuotaStore(inner, Caches.<LimitBreachQuota>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LimitBreachQuota> findLimitBreachQuotas(LimitBreachQuotaStore store, LimitBreachQuotaQuery query) {
        return query.apply(store.list());
    }
}
