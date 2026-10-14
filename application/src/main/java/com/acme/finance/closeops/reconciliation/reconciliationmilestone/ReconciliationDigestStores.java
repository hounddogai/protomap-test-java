package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationDigestStores {
    private ReconciliationDigestStores() {}

    public static ReconciliationDigestStore newMemoryReconciliationDigestStore() {
        return new MemoryReconciliationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationDigestStore newCachedReconciliationDigestStore(ReconciliationDigestStore inner, int ttl, Clock clock) {
        return new CachedReconciliationDigestStore(
                inner,
                Caches.<ReconciliationDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationDigest> findReconciliationDigests(ReconciliationDigestStore store, ReconciliationDigestQuery query) {
        return query.apply(store.list());
    }
}
