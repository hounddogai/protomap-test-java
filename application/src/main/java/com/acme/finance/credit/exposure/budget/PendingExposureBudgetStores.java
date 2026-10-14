package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingExposureBudgetStores {
    private PendingExposureBudgetStores() {}

    public static PendingExposureBudgetStore newMemoryPendingExposureBudgetStore() {
        return new MemoryPendingExposureBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingExposureBudgetStore newCachedPendingExposureBudgetStore(PendingExposureBudgetStore inner, int ttl, Clock clock) {
        return new CachedPendingExposureBudgetStore(
                inner,
                Caches.<PendingExposureBudget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingExposureBudget> findPendingExposureBudgets(PendingExposureBudgetStore store, PendingExposureBudgetQuery query) {
        return query.apply(store.list());
    }
}
