package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationManifestStores {
    private ReconciliationManifestStores() {}

    public static ReconciliationManifestStore newMemoryReconciliationManifestStore() {
        return new MemoryReconciliationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationManifestStore newCachedReconciliationManifestStore(ReconciliationManifestStore inner, int ttl, Clock clock) {
        return new CachedReconciliationManifestStore(
                inner,
                Caches.<ReconciliationManifest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationManifest> findReconciliationManifests(ReconciliationManifestStore store, ReconciliationManifestQuery query) {
        return query.apply(store.list());
    }
}
