package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentBudgetStores {
    private CommitmentBudgetStores() {}

    public static CommitmentBudgetStore newMemoryCommitmentBudgetStore() {
        return new MemoryCommitmentBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentBudgetStore newCachedCommitmentBudgetStore(CommitmentBudgetStore inner, int ttl, Clock clock) {
        return new CachedCommitmentBudgetStore(inner, Caches.<CommitmentBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CommitmentBudget> findCommitmentBudgets(CommitmentBudgetStore store, CommitmentBudgetQuery query) {
        return query.apply(store.list());
    }
}
