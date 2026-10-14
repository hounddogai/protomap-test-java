package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementRollupStores {
    private BankStatementRollupStores() {}

    public static BankStatementRollupStore newMemoryBankStatementRollupStore() {
        return new MemoryBankStatementRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementRollupStore newCachedBankStatementRollupStore(BankStatementRollupStore inner, int ttl, Clock clock) {
        return new CachedBankStatementRollupStore(
                inner,
                Caches.<BankStatementRollup>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementRollup> findBankStatementRollups(BankStatementRollupStore store, BankStatementRollupQuery query) {
        return query.apply(store.list());
    }
}
