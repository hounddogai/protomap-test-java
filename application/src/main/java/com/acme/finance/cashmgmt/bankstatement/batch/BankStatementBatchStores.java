package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementBatchStores {
    private BankStatementBatchStores() {}

    public static BankStatementBatchStore newMemoryBankStatementBatchStore() {
        return new MemoryBankStatementBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementBatchStore newCachedBankStatementBatchStore(BankStatementBatchStore inner, int ttl, Clock clock) {
        return new CachedBankStatementBatchStore(inner, Caches.<BankStatementBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BankStatementBatch> findBankStatementBatches(BankStatementBatchStore store, BankStatementBatchQuery query) {
        return query.apply(store.list());
    }
}
