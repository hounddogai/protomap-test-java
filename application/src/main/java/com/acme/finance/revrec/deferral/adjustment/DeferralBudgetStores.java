package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralBudgetStores {
    private DeferralBudgetStores() {}

    public static DeferralBudgetStore newMemoryDeferralBudgetStore() {
        return new MemoryDeferralBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralBudgetStore newCachedDeferralBudgetStore(DeferralBudgetStore inner, int ttl, Clock clock) {
        return new CachedDeferralBudgetStore(inner, Caches.<DeferralBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralBudget> findDeferralBudgets(DeferralBudgetStore store, DeferralBudgetQuery query) {
        return query.apply(store.list());
    }
}
