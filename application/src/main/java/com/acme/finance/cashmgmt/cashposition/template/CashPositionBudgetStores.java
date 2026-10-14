package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionBudgetStores {
    private CashPositionBudgetStores() {}

    public static CashPositionBudgetStore newMemoryCashPositionBudgetStore() {
        return new MemoryCashPositionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionBudgetStore newCachedCashPositionBudgetStore(CashPositionBudgetStore inner, int ttl, Clock clock) {
        return new CachedCashPositionBudgetStore(inner, Caches.<CashPositionBudget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CashPositionBudget> findCashPositionBudgets(CashPositionBudgetStore store, CashPositionBudgetQuery query) {
        return query.apply(store.list());
    }
}
