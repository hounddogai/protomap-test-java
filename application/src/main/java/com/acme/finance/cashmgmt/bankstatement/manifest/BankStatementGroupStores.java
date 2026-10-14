package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementGroupStores {
    private BankStatementGroupStores() {}

    public static BankStatementGroupStore newMemoryBankStatementGroupStore() {
        return new MemoryBankStatementGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementGroupStore newCachedBankStatementGroupStore(BankStatementGroupStore inner, int ttl, Clock clock) {
        return new CachedBankStatementGroupStore(inner, Caches.<BankStatementGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BankStatementGroup> findBankStatementGroups(BankStatementGroupStore store, BankStatementGroupQuery query) {
        return query.apply(store.list());
    }
}
