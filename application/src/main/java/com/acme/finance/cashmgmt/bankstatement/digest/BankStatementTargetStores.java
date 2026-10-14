package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementTargetStores {
    private BankStatementTargetStores() {}

    public static BankStatementTargetStore newMemoryBankStatementTargetStore() {
        return new MemoryBankStatementTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementTargetStore newCachedBankStatementTargetStore(BankStatementTargetStore inner, int ttl, Clock clock) {
        return new CachedBankStatementTargetStore(
                inner,
                Caches.<BankStatementTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementTarget> findBankStatementTargets(BankStatementTargetStore store, BankStatementTargetQuery query) {
        return query.apply(store.list());
    }
}
