package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualBankStatementGroupStores {
    private ManualBankStatementGroupStores() {}

    public static ManualBankStatementGroupStore newMemoryManualBankStatementGroupStore() {
        return new MemoryManualBankStatementGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualBankStatementGroupStore newCachedManualBankStatementGroupStore(ManualBankStatementGroupStore inner, int ttl, Clock clock) {
        return new CachedManualBankStatementGroupStore(
                inner,
                Caches.<ManualBankStatementGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualBankStatementGroup> findManualBankStatementGroups(ManualBankStatementGroupStore store, ManualBankStatementGroupQuery query) {
        return query.apply(store.list());
    }
}
