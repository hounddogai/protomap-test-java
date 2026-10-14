package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardManifestStores {
    private PurchaseCardManifestStores() {}

    public static PurchaseCardManifestStore newMemoryPurchaseCardManifestStore() {
        return new MemoryPurchaseCardManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardManifestStore newCachedPurchaseCardManifestStore(PurchaseCardManifestStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardManifestStore(
                inner,
                Caches.<PurchaseCardManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardManifest> findPurchaseCardManifests(PurchaseCardManifestStore store, PurchaseCardManifestQuery query) {
        return query.apply(store.list());
    }
}
