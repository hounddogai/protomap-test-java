package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAccrualManifestStores {
    private TieredAccrualManifestStores() {}

    public static TieredAccrualManifestStore newMemoryTieredAccrualManifestStore() {
        return new MemoryTieredAccrualManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAccrualManifestStore newCachedTieredAccrualManifestStore(TieredAccrualManifestStore inner, int ttl, Clock clock) {
        return new CachedTieredAccrualManifestStore(
                inner,
                Caches.<TieredAccrualManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredAccrualManifest> findTieredAccrualManifests(TieredAccrualManifestStore store, TieredAccrualManifestQuery query) {
        return query.apply(store.list());
    }
}
