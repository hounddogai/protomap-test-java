package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationBudgetStores {
    private ConsolidationBudgetStores() {}

    public static ConsolidationBudgetStore newMemoryConsolidationBudgetStore() {
        return new MemoryConsolidationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationBudgetStore newCachedConsolidationBudgetStore(ConsolidationBudgetStore inner, int ttl, Clock clock) {
        return new CachedConsolidationBudgetStore(
                inner,
                Caches.<ConsolidationBudget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationBudget> findConsolidationBudgets(ConsolidationBudgetStore store, ConsolidationBudgetQuery query) {
        return query.apply(store.list());
    }
}
