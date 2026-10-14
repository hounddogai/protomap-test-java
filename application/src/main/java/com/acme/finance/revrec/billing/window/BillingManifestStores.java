package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingManifestStores {
    private BillingManifestStores() {}

    public static BillingManifestStore newMemoryBillingManifestStore() {
        return new MemoryBillingManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingManifestStore newCachedBillingManifestStore(BillingManifestStore inner, int ttl, Clock clock) {
        return new CachedBillingManifestStore(inner, Caches.<BillingManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BillingManifest> findBillingManifests(BillingManifestStore store, BillingManifestQuery query) {
        return query.apply(store.list());
    }
}
