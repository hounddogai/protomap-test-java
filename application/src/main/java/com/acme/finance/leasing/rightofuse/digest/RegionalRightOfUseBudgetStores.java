package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalRightOfUseBudgetStores {
    private RegionalRightOfUseBudgetStores() {}

    public static RegionalRightOfUseBudgetStore newMemoryRegionalRightOfUseBudgetStore() {
        return new MemoryRegionalRightOfUseBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalRightOfUseBudgetStore newCachedRegionalRightOfUseBudgetStore(RegionalRightOfUseBudgetStore inner, int ttl, Clock clock) {
        return new CachedRegionalRightOfUseBudgetStore(
                inner,
                Caches.<RegionalRightOfUseBudget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalRightOfUseBudget> findRegionalRightOfUseBudgets(RegionalRightOfUseBudgetStore store, RegionalRightOfUseBudgetQuery query) {
        return query.apply(store.list());
    }
}
