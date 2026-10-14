package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedRatingBudgetStores {
    private BatchedRatingBudgetStores() {}

    public static BatchedRatingBudgetStore newMemoryBatchedRatingBudgetStore() {
        return new MemoryBatchedRatingBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedRatingBudgetStore newCachedBatchedRatingBudgetStore(BatchedRatingBudgetStore inner, int ttl, Clock clock) {
        return new CachedBatchedRatingBudgetStore(inner, Caches.<BatchedRatingBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedRatingBudget> findBatchedRatingBudgets(BatchedRatingBudgetStore store, BatchedRatingBudgetQuery query) {
        return query.apply(store.list());
    }
}
