package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationOverrideStores {
    private ReconciliationOverrideStores() {}

    public static ReconciliationOverrideStore newMemoryReconciliationOverrideStore() {
        return new MemoryReconciliationOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationOverrideStore newCachedReconciliationOverrideStore(ReconciliationOverrideStore inner, int ttl, Clock clock) {
        return new CachedReconciliationOverrideStore(
                inner,
                Caches.<ReconciliationOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationOverride> findReconciliationOverrides(ReconciliationOverrideStore store, ReconciliationOverrideQuery query) {
        return query.apply(store.list());
    }
}
