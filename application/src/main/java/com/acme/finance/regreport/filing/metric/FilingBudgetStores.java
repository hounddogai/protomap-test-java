package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingBudgetStores {
    private FilingBudgetStores() {}

    public static FilingBudgetStore newMemoryFilingBudgetStore() {
        return new MemoryFilingBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingBudgetStore newCachedFilingBudgetStore(FilingBudgetStore inner, int ttl, Clock clock) {
        return new CachedFilingBudgetStore(inner, Caches.<FilingBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingBudget> findFilingBudgets(FilingBudgetStore store, FilingBudgetQuery query) {
        return query.apply(store.list());
    }
}
