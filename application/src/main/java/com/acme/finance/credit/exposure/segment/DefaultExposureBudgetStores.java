package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultExposureBudgetStores {
    private DefaultExposureBudgetStores() {}

    public static DefaultExposureBudgetStore newMemoryDefaultExposureBudgetStore() {
        return new MemoryDefaultExposureBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultExposureBudgetStore newCachedDefaultExposureBudgetStore(DefaultExposureBudgetStore inner, int ttl, Clock clock) {
        return new CachedDefaultExposureBudgetStore(
                inner,
                Caches.<DefaultExposureBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultExposureBudget> findDefaultExposureBudgets(DefaultExposureBudgetStore store, DefaultExposureBudgetQuery query) {
        return query.apply(store.list());
    }
}
