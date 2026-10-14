package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationTierStores {
    private ReconciliationTierStores() {}

    public static ReconciliationTierStore newMemoryReconciliationTierStore() {
        return new MemoryReconciliationTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationTierStore newCachedReconciliationTierStore(ReconciliationTierStore inner, int ttl, Clock clock) {
        return new CachedReconciliationTierStore(inner, Caches.<ReconciliationTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ReconciliationTier> findReconciliationTiers(ReconciliationTierStore store, ReconciliationTierQuery query) {
        return query.apply(store.list());
    }
}
