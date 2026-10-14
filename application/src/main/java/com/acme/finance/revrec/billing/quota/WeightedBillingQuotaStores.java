package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedBillingQuotaStores {
    private WeightedBillingQuotaStores() {}

    public static WeightedBillingQuotaStore newMemoryWeightedBillingQuotaStore() {
        return new MemoryWeightedBillingQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedBillingQuotaStore newCachedWeightedBillingQuotaStore(WeightedBillingQuotaStore inner, int ttl, Clock clock) {
        return new CachedWeightedBillingQuotaStore(
                inner,
                Caches.<WeightedBillingQuota>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedBillingQuota> findWeightedBillingQuotas(WeightedBillingQuotaStore store, WeightedBillingQuotaQuery query) {
        return query.apply(store.list());
    }
}
