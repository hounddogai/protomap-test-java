package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationGroupStores {
    private ReconciliationGroupStores() {}

    public static ReconciliationGroupStore newMemoryReconciliationGroupStore() {
        return new MemoryReconciliationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationGroupStore newCachedReconciliationGroupStore(ReconciliationGroupStore inner, int ttl, Clock clock) {
        return new CachedReconciliationGroupStore(
                inner,
                Caches.<ReconciliationGroup>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationGroup> findReconciliationGroups(ReconciliationGroupStore store, ReconciliationGroupQuery query) {
        return query.apply(store.list());
    }
}
