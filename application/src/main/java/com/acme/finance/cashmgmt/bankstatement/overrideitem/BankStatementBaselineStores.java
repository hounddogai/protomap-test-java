package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementBaselineStores {
    private BankStatementBaselineStores() {}

    public static BankStatementBaselineStore newMemoryBankStatementBaselineStore() {
        return new MemoryBankStatementBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementBaselineStore newCachedBankStatementBaselineStore(BankStatementBaselineStore inner, int ttl, Clock clock) {
        return new CachedBankStatementBaselineStore(
                inner,
                Caches.<BankStatementBaseline>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementBaseline> findBankStatementBaselines(BankStatementBaselineStore store, BankStatementBaselineQuery query) {
        return query.apply(store.list());
    }
}
