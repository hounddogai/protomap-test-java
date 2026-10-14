package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineBudgetStores {
    private CreditLineBudgetStores() {}

    public static CreditLineBudgetStore newMemoryCreditLineBudgetStore() {
        return new MemoryCreditLineBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineBudgetStore newCachedCreditLineBudgetStore(CreditLineBudgetStore inner, int ttl, Clock clock) {
        return new CachedCreditLineBudgetStore(inner, Caches.<CreditLineBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineBudget> findCreditLineBudgets(CreditLineBudgetStore store, CreditLineBudgetQuery query) {
        return query.apply(store.list());
    }
}
