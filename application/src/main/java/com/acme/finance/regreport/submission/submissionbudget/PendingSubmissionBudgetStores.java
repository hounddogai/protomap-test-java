package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingSubmissionBudgetStores {
    private PendingSubmissionBudgetStores() {}

    public static PendingSubmissionBudgetStore newMemoryPendingSubmissionBudgetStore() {
        return new MemoryPendingSubmissionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingSubmissionBudgetStore newCachedPendingSubmissionBudgetStore(PendingSubmissionBudgetStore inner, int ttl, Clock clock) {
        return new CachedPendingSubmissionBudgetStore(
                inner,
                Caches.<PendingSubmissionBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingSubmissionBudget> findPendingSubmissionBudgets(PendingSubmissionBudgetStore store, PendingSubmissionBudgetQuery query) {
        return query.apply(store.list());
    }
}
