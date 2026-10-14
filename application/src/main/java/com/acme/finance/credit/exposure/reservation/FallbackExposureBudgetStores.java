package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackExposureBudgetStores {
    private FallbackExposureBudgetStores() {}

    public static FallbackExposureBudgetStore newMemoryFallbackExposureBudgetStore() {
        return new MemoryFallbackExposureBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackExposureBudgetStore newCachedFallbackExposureBudgetStore(FallbackExposureBudgetStore inner, int ttl, Clock clock) {
        return new CachedFallbackExposureBudgetStore(
                inner,
                Caches.<FallbackExposureBudget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackExposureBudget> findFallbackExposureBudgets(FallbackExposureBudgetStore store, FallbackExposureBudgetQuery query) {
        return query.apply(store.list());
    }
}
