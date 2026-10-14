package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredSubmissionBudgetStores {
    private TieredSubmissionBudgetStores() {}

    public static TieredSubmissionBudgetStore newMemoryTieredSubmissionBudgetStore() {
        return new MemoryTieredSubmissionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredSubmissionBudgetStore newCachedTieredSubmissionBudgetStore(TieredSubmissionBudgetStore inner, int ttl, Clock clock) {
        return new CachedTieredSubmissionBudgetStore(
                inner,
                Caches.<TieredSubmissionBudget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredSubmissionBudget> findTieredSubmissionBudgets(TieredSubmissionBudgetStore store, TieredSubmissionBudgetQuery query) {
        return query.apply(store.list());
    }
}
