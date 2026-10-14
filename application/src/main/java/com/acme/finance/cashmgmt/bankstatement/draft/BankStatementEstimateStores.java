package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementEstimateStores {
    private BankStatementEstimateStores() {}

    public static BankStatementEstimateStore newMemoryBankStatementEstimateStore() {
        return new MemoryBankStatementEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementEstimateStore newCachedBankStatementEstimateStore(BankStatementEstimateStore inner, int ttl, Clock clock) {
        return new CachedBankStatementEstimateStore(
                inner,
                Caches.<BankStatementEstimate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementEstimate> findBankStatementEstimates(BankStatementEstimateStore store, BankStatementEstimateQuery query) {
        return query.apply(store.list());
    }
}
