package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementRequestStores {
    private BankStatementRequestStores() {}

    public static BankStatementRequestStore newMemoryBankStatementRequestStore() {
        return new MemoryBankStatementRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementRequestStore newCachedBankStatementRequestStore(BankStatementRequestStore inner, int ttl, Clock clock) {
        return new CachedBankStatementRequestStore(
                inner,
                Caches.<BankStatementRequest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementRequest> findBankStatementRequests(BankStatementRequestStore store, BankStatementRequestQuery query) {
        return query.apply(store.list());
    }
}
