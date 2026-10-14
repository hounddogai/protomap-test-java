package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementExceptionStores {
    private BankStatementExceptionStores() {}

    public static BankStatementExceptionStore newMemoryBankStatementExceptionStore() {
        return new MemoryBankStatementExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementExceptionStore newCachedBankStatementExceptionStore(BankStatementExceptionStore inner, int ttl, Clock clock) {
        return new CachedBankStatementExceptionStore(
                inner,
                Caches.<BankStatementException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementException> findBankStatementExceptions(BankStatementExceptionStore store, BankStatementExceptionQuery query) {
        return query.apply(store.list());
    }
}
