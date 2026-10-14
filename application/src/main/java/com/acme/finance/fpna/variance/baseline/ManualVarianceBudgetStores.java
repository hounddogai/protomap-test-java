package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualVarianceBudgetStores {
    private ManualVarianceBudgetStores() {}

    public static ManualVarianceBudgetStore newMemoryManualVarianceBudgetStore() {
        return new MemoryManualVarianceBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualVarianceBudgetStore newCachedManualVarianceBudgetStore(ManualVarianceBudgetStore inner, int ttl, Clock clock) {
        return new CachedManualVarianceBudgetStore(
                inner,
                Caches.<ManualVarianceBudget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualVarianceBudget> findManualVarianceBudgets(ManualVarianceBudgetStore store, ManualVarianceBudgetQuery query) {
        return query.apply(store.list());
    }
}
