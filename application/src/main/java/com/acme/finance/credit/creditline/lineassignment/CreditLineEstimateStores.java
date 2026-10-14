package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineEstimateStores {
    private CreditLineEstimateStores() {}

    public static CreditLineEstimateStore newMemoryCreditLineEstimateStore() {
        return new MemoryCreditLineEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineEstimateStore newCachedCreditLineEstimateStore(CreditLineEstimateStore inner, int ttl, Clock clock) {
        return new CachedCreditLineEstimateStore(inner, Caches.<CreditLineEstimate>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CreditLineEstimate> findCreditLineEstimates(CreditLineEstimateStore store, CreditLineEstimateQuery query) {
        return query.apply(store.list());
    }
}
