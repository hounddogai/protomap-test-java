package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingAccrualManifestStores {
    private PendingAccrualManifestStores() {}

    public static PendingAccrualManifestStore newMemoryPendingAccrualManifestStore() {
        return new MemoryPendingAccrualManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingAccrualManifestStore newCachedPendingAccrualManifestStore(PendingAccrualManifestStore inner, int ttl, Clock clock) {
        return new CachedPendingAccrualManifestStore(
                inner,
                Caches.<PendingAccrualManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingAccrualManifest> findPendingAccrualManifests(PendingAccrualManifestStore store, PendingAccrualManifestQuery query) {
        return query.apply(store.list());
    }
}
