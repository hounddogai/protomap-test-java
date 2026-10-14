package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationClaimStores {
    private ReconciliationClaimStores() {}

    public static ReconciliationClaimStore newMemoryReconciliationClaimStore() {
        return new MemoryReconciliationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationClaimStore newCachedReconciliationClaimStore(ReconciliationClaimStore inner, int ttl, Clock clock) {
        return new CachedReconciliationClaimStore(inner, Caches.<ReconciliationClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ReconciliationClaim> findReconciliationClaims(ReconciliationClaimStore store, ReconciliationClaimQuery query) {
        return query.apply(store.list());
    }
}
