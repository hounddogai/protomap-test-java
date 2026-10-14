package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundBudgetStores {
    private FundBudgetStores() {}

    public static FundBudgetStore newMemoryFundBudgetStore() {
        return new MemoryFundBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundBudgetStore newCachedFundBudgetStore(FundBudgetStore inner, int ttl, Clock clock) {
        return new CachedFundBudgetStore(inner, Caches.<FundBudget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FundBudget> findFundBudgets(FundBudgetStore store, FundBudgetQuery query) {
        return query.apply(store.list());
    }
}
