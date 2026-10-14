package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationQuotaStores {
    private AmortizationQuotaStores() {}

    public static AmortizationQuotaStore newMemoryAmortizationQuotaStore() {
        return new MemoryAmortizationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationQuotaStore newCachedAmortizationQuotaStore(AmortizationQuotaStore inner, int ttl, Clock clock) {
        return new CachedAmortizationQuotaStore(inner, Caches.<AmortizationQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AmortizationQuota> findAmortizationQuotas(AmortizationQuotaStore store, AmortizationQuotaQuery query) {
        return query.apply(store.list());
    }
}
