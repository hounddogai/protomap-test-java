package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredRightOfUseBudgetStores {
    private TieredRightOfUseBudgetStores() {}

    public static TieredRightOfUseBudgetStore newMemoryTieredRightOfUseBudgetStore() {
        return new MemoryTieredRightOfUseBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredRightOfUseBudgetStore newCachedTieredRightOfUseBudgetStore(TieredRightOfUseBudgetStore inner, int ttl, Clock clock) {
        return new CachedTieredRightOfUseBudgetStore(
                inner,
                Caches.<TieredRightOfUseBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredRightOfUseBudget> findTieredRightOfUseBudgets(TieredRightOfUseBudgetStore store, TieredRightOfUseBudgetQuery query) {
        return query.apply(store.list());
    }
}
