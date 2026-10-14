package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingBankStatementEstimateStores {
    private PendingBankStatementEstimateStores() {}

    public static PendingBankStatementEstimateStore newMemoryPendingBankStatementEstimateStore() {
        return new MemoryPendingBankStatementEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingBankStatementEstimateStore newCachedPendingBankStatementEstimateStore(PendingBankStatementEstimateStore inner, int ttl, Clock clock) {
        return new CachedPendingBankStatementEstimateStore(
                inner,
                Caches.<PendingBankStatementEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingBankStatementEstimate> findPendingBankStatementEstimates(PendingBankStatementEstimateStore store, PendingBankStatementEstimateQuery query) {
        return query.apply(store.list());
    }
}
