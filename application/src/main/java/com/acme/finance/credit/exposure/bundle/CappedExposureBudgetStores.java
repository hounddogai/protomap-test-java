package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedExposureBudgetStores {
    private CappedExposureBudgetStores() {}

    public static CappedExposureBudgetStore newMemoryCappedExposureBudgetStore() {
        return new MemoryCappedExposureBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedExposureBudgetStore newCachedCappedExposureBudgetStore(CappedExposureBudgetStore inner, int ttl, Clock clock) {
        return new CachedCappedExposureBudgetStore(
                inner,
                Caches.<CappedExposureBudget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedExposureBudget> findCappedExposureBudgets(CappedExposureBudgetStore store, CappedExposureBudgetQuery query) {
        return query.apply(store.list());
    }
}
