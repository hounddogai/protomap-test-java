package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseBudgetStores {
    private RightOfUseBudgetStores() {}

    public static RightOfUseBudgetStore newMemoryRightOfUseBudgetStore() {
        return new MemoryRightOfUseBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseBudgetStore newCachedRightOfUseBudgetStore(RightOfUseBudgetStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseBudgetStore(inner, Caches.<RightOfUseBudget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RightOfUseBudget> findRightOfUseBudgets(RightOfUseBudgetStore store, RightOfUseBudgetQuery query) {
        return query.apply(store.list());
    }
}
