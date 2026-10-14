package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackRightOfUseBudgetStores {
    private FallbackRightOfUseBudgetStores() {}

    public static FallbackRightOfUseBudgetStore newMemoryFallbackRightOfUseBudgetStore() {
        return new MemoryFallbackRightOfUseBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackRightOfUseBudgetStore newCachedFallbackRightOfUseBudgetStore(FallbackRightOfUseBudgetStore inner, int ttl, Clock clock) {
        return new CachedFallbackRightOfUseBudgetStore(
                inner,
                Caches.<FallbackRightOfUseBudget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackRightOfUseBudget> findFallbackRightOfUseBudgets(FallbackRightOfUseBudgetStore store, FallbackRightOfUseBudgetQuery query) {
        return query.apply(store.list());
    }
}
