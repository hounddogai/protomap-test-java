package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingBudgetStores {
    private WithholdingBudgetStores() {}

    public static WithholdingBudgetStore newMemoryWithholdingBudgetStore() {
        return new MemoryWithholdingBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingBudgetStore newCachedWithholdingBudgetStore(WithholdingBudgetStore inner, int ttl, Clock clock) {
        return new CachedWithholdingBudgetStore(inner, Caches.<WithholdingBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<WithholdingBudget> findWithholdingBudgets(WithholdingBudgetStore store, WithholdingBudgetQuery query) {
        return query.apply(store.list());
    }
}
